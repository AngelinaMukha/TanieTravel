package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.dto.CreateTravelRequest;
import com.tanietravel.tanie_travel_backend.dto.TravelOfferResponse;
import com.tanietravel.tanie_travel_backend.dto.TravelRequestResponse;
import com.tanietravel.tanie_travel_backend.dto.UpdateTravelRequest;
import com.tanietravel.tanie_travel_backend.entity.*;
import com.tanietravel.tanie_travel_backend.enums.TravelRequestStatus;
import com.tanietravel.tanie_travel_backend.mapper.TravelOfferMapper;
import com.tanietravel.tanie_travel_backend.mapper.TravelRequestMapper;
import com.tanietravel.tanie_travel_backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TravelRequestService {

    private final TravelRequestRepository travelRequestRepository;
    private final UserRepository userRepository;
    private final DestinationRepository destinationRepository;
    private final DepartureCityRepository departureCityRepository;
    private final TravelRequestMapper travelRequestMapper;
    private final RequestOfferRepository requestOfferRepository;
    private final TravelOfferRepository travelOfferRepository;
    private final TravelOfferMapper travelOfferMapper;

    @Transactional
    public TravelRequestResponse createRequest(Long userId, CreateTravelRequest request) {

        User customer = getActiveUser(userId);

        if (!"CUSTOMER".equals(customer.getRole().getName())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only customers can create travel requests");
        }

        validateRequest(request);

        Destination destination = destinationRepository.findById(request.destinationId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Destination not found"));

        DepartureCity departureCity = departureCityRepository.findById(request.departureCityId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Departure city not found"));

        TravelRequest travelRequest = new TravelRequest();
        travelRequest.setCustomer(customer);
        travelRequest.setDestination(destination);
        travelRequest.setDepartureCity(departureCity);
        travelRequest.setDepartureDateFrom(request.departureDateFrom());
        travelRequest.setDepartureDateTo(request.departureDateTo());
        travelRequest.setNightsFrom(request.nightsFrom());
        travelRequest.setNightsTo(request.nightsTo());
        travelRequest.setAdults(request.adults());
        travelRequest.setChildren(request.children());
        travelRequest.setMaxPrice(request.maxPrice());
        travelRequest.setComment(request.comment());
        travelRequest.setStatus(TravelRequestStatus.NEW);

        TravelRequest savedRequest = travelRequestRepository.save(travelRequest);

        return travelRequestMapper.toResponse(savedRequest);
    }

    //so for customer it retrieves his owm requests,
    //but for agent/admin it retrieves all latest requests of all customers
    @Transactional(readOnly = true)
    public List<TravelRequestResponse> getRequests(Long userId) {
        User user = getActiveUser(userId);
        String role = user.getRole().getName();
        List<TravelRequest> requests;
        if ("CUSTOMER".equals(role)) {
            requests = travelRequestRepository.findByCustomerIdOrderByCreatedAtDesc(userId);

        } else if ("AGENT".equals(role) || "ADMIN".equals(role)) {
            requests = travelRequestRepository.findAllByOrderByCreatedAtDesc();

        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Unsupported user role");
        }

        List<TravelRequestResponse> response = new ArrayList<>();
        for (TravelRequest request : requests) {
            response.add(travelRequestMapper.toResponse(request));
        }

        return response;
    }

    //    to retrieve Travel request details
    @Transactional(readOnly = true)
    public TravelRequestResponse getRequest(Long userId, Long requestId) {
        TravelRequest travelRequest = getAccessibleRequestForThatUser(userId, requestId);

        return travelRequestMapper.toResponse(travelRequest);
    }

    //    to create many to many by creating RequestOffer
    @Transactional
    public TravelOfferResponse recommendOffer(Long userId, Long requestId, Long offerId) {
        TravelRequest travelRequest = getManageableRequest(userId, requestId);

        TravelOffer travelOffer = travelOfferRepository.findById(offerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Travel offer not found"));

        if (!travelOffer.isActive() || travelOffer.getDepartureDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Travel offer is unavailable");
        }

        if (requestOfferRepository.findByTravelRequestIdAndTravelOfferId(requestId, offerId).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Travel offer is already recommended");
        }

        RequestOffer requestOffer = new RequestOffer();
        requestOffer.setTravelRequest(travelRequest);
        requestOffer.setTravelOffer(travelOffer);

        requestOfferRepository.save(requestOffer);

        return travelOfferMapper.toResponse(travelOffer);
    }

    @Transactional(readOnly = true)
    public List<TravelOfferResponse> getRecommendedOffers(Long userId, Long requestId) {
        TravelRequest travelRequest = getAccessibleRequestForThatUser(userId, requestId);

        List<RequestOffer> requestOffers = requestOfferRepository.findByTravelRequestIdOrderByCreatedAtDesc(travelRequest.getId());
        List<TravelOfferResponse> response = new ArrayList<>();

        for (RequestOffer requestOffer : requestOffers) {
            response.add(travelOfferMapper.toResponse(requestOffer.getTravelOffer()));
        }

        return response;
    }

    @Transactional
    public void removeRecommendedOffer(Long userId, Long requestId, Long offerId) {
        TravelRequest travelRequest = getManageableRequest(userId, requestId);

        RequestOffer requestOffer = requestOfferRepository
                .findByTravelRequestIdAndTravelOfferId(requestId, offerId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Recommended offer not found")
                );

        requestOfferRepository.delete(requestOffer);
    }

    @Transactional
    public TravelRequestResponse updateRequest(Long userId, Long requestId, UpdateTravelRequest request) {
        TravelRequest travelRequest = getManageableRequest(userId, requestId);

        if (request.status() != null && !request.status().equals(travelRequest.getStatus())) {
            travelRequest.setStatus(request.status());
        }

        if (request.agentComment() != null && !request.agentComment().equalsIgnoreCase(travelRequest.getAgentComment())) {
            travelRequest.setAgentComment(request.agentComment());
        }

        TravelRequest savedRequest = travelRequestRepository.saveAndFlush(travelRequest);

        return travelRequestMapper.toResponse(savedRequest);
    }

    private void validateRequest(CreateTravelRequest request) {
        if (request.departureDateFrom().isAfter(request.departureDateTo())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid departure date range");
        }

        if (request.nightsFrom() > request.nightsTo()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid nights range");
        }
    }

    private TravelRequest getAccessibleRequestForThatUser(Long userId, Long requestId) {
        User user = getActiveUser(userId);
        TravelRequest travelRequest = findTravelRequest(requestId);

        if (isAgentOrAdmin(user)) {
            return travelRequest;
        }

        if ("CUSTOMER".equals(user.getRole().getName()) && travelRequest.getCustomer().getId().equals(userId)) {
            return travelRequest;
        }

        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
    }

    private TravelRequest getManageableRequest(Long userId, Long requestId) {
        User user = getActiveUser(userId);

        if (!isAgentOrAdmin(user)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only agency staff can manage travel requests");
        }

        return findTravelRequest(requestId);
    }

    private User getActiveUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (!user.isActive()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User is inactive");
        }

        return user;
    }

    private TravelRequest findTravelRequest(Long requestId) {
        return travelRequestRepository.findById(requestId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Travel request not found"));
    }

    private boolean isAgentOrAdmin(User user) {
        String role = user.getRole().getName();
        return "AGENT".equals(role) || "ADMIN".equals(role);
    }

}