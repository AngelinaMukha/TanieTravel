package com.tanietravel.tanie_travel_backend.integration.merlinx.sync;

import com.tanietravel.tanie_travel_backend.entity.*;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.MerlinxOfferResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.accommodation.AccommodationResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.base.BaseResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.mapper.MerlinxHotelMapper;
import com.tanietravel.tanie_travel_backend.integration.merlinx.sync.model.MerlinxCatalogEntities;
import com.tanietravel.tanie_travel_backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MerlinxCatalogPersistenceService {

    private final CountryRepository countryRepository;
    private final DestinationRepository destinationRepository;
    private final HotelRepository hotelRepository;
    private final DepartureCityRepository departureCityRepository;
    private final TourOperatorRepository tourOperatorRepository;
    private final MealTypeRepository mealTypeRepository;

    private final MerlinxHotelMapper hotelMapper;

    public MerlinxCatalogEntities resolve(MerlinxOfferResponse response) {
        BaseResponse base = response.getBase();
        AccommodationResponse accommodation = response.getAccommodation();

        Country country = upsertCountry(base);
        Destination destination = upsertDestination(base, country);
        Hotel hotel = upsertHotel(accommodation, destination);
        DepartureCity departureCity = upsertDepartureCity(base);
        TourOperator tourOperator = upsertTourOperator(base);
        MealType mealType = upsertMealType(accommodation);

        return new MerlinxCatalogEntities(country, destination, hotel, departureCity, tourOperator, mealType);
    }

    private Country upsertCountry(BaseResponse base) {
        var source = base.getCountry();

        Country country = countryRepository
                .findByExternalId(source.getId())
                .orElseGet(Country::new);

        country.setExternalId(source.getId());
        country.setName(source.getName());

        return countryRepository.save(country);
    }

    private Destination upsertDestination(BaseResponse base, Country country) {
        String externalId = base.getDestinationLocation().getId();

        Destination destination = destinationRepository
                .findByExternalId(externalId)
                .orElseGet(Destination::new);

        destination.setExternalId(externalId);
        destination.setName(base.getRegion().getName());
        destination.setCountry(country);

        return destinationRepository.save(destination);

    }

    private Hotel upsertHotel(AccommodationResponse accommodation, Destination destination) {
        String externalId = accommodation.getXCode().getId().toString();

        Hotel hotel = hotelRepository
                .findByExternalId(externalId)
                .orElseGet(Hotel::new);

        hotel.setExternalId(externalId);
        hotel.setDestination(destination);

        hotelMapper.update(accommodation, hotel);
        return hotelRepository.save(hotel);
    }

    private DepartureCity upsertDepartureCity(BaseResponse base) {
        var location = base.getDepartureLocation();

        DepartureCity departureCity = departureCityRepository
                .findByExternalId(location.getId())
                .orElseGet(DepartureCity::new);

        departureCity.setExternalId(location.getId());
        departureCity.setName(location.getName());

        return departureCityRepository.save(departureCity);
    }


    private TourOperator upsertTourOperator(BaseResponse base) {
        String externalId = base.getOperator();

        TourOperator tourOperator = tourOperatorRepository
                .findByExternalId(externalId)
                .orElseGet(TourOperator::new);

        tourOperator.setExternalId(externalId);
        tourOperator.setName(base.getOperatorDesc());

        return tourOperatorRepository.save(tourOperator);
    }

    private MealType upsertMealType(AccommodationResponse accommodation) {
        var source = accommodation.getXService();
        String externalId = source.getId().toString();

        MealType mealType = mealTypeRepository
                .findByExternalId(externalId)
                .orElseGet(MealType::new);

        mealType.setExternalId(externalId);
        mealType.setName(source.getName());

        return mealTypeRepository.save(mealType);
    }
}
