package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.entity.OfferPriceProfile;
import com.tanietravel.tanie_travel_backend.entity.PriceRecord;
import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import com.tanietravel.tanie_travel_backend.mapper.PriceRecordMapper;
import com.tanietravel.tanie_travel_backend.repository.OfferPriceProfileRepository;
import com.tanietravel.tanie_travel_backend.repository.PriceRecordRepository;
import com.tanietravel.tanie_travel_backend.repository.TravelOfferRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PriceHistoryServiceTest {

    private static final BigDecimal PRICE_834 = new BigDecimal("834.00");
    private static final BigDecimal PRICE_790 = new BigDecimal("790.00");
    private static final LocalDate DEPARTURE_DATE = LocalDate.of(2027, 1, 15);

    @Mock
    private PriceRecordRepository priceRecordRepository;

    @Mock
    private OfferPriceProfileRepository offerPriceProfileRepository;

    @Mock
    private TravelOfferRepository travelOfferRepository;

    @Mock
    private PriceRecordMapper priceRecordMapper;

    @InjectMocks
    private PriceHistoryService priceHistoryService;

    @Captor
    private ArgumentCaptor<PriceRecord> priceRecordCaptor;

    @Test
    void shouldRecordInitialPrice() {
        TravelOffer travelOffer = createTravelOffer(PRICE_834);

        when(priceRecordRepository.findTopByOfferPriceProfileIdAndDepartureDateOrderByRecordedAtDesc(
                travelOffer.getOfferPriceProfile().getId(), DEPARTURE_DATE)
        ).thenReturn(Optional.empty());

        priceHistoryService.recordPrice(travelOffer);

        verify(priceRecordRepository).save(priceRecordCaptor.capture());

        PriceRecord savedRecord = priceRecordCaptor.getValue();

        assertSame(travelOffer.getOfferPriceProfile(), savedRecord.getOfferPriceProfile());
        assertEquals(DEPARTURE_DATE, savedRecord.getDepartureDate());
        assertPriceEquals(PRICE_834, savedRecord.getPrice());

        assertPriceEquals(PRICE_834, travelOffer.getOfferPriceProfile().getMinPriceAllTime());
        assertEquals(1L, travelOffer.getOfferPriceProfile().getPriceRecordsCount());

        verify(offerPriceProfileRepository).save(travelOffer.getOfferPriceProfile());
    }

    @Test
    void shouldNotRecordSamePrice() {
        TravelOffer travelOffer = createTravelOffer(PRICE_834);

        PriceRecord latestRecord = new PriceRecord();
        latestRecord.setPrice(new BigDecimal("834.0"));

        when(priceRecordRepository.findTopByOfferPriceProfileIdAndDepartureDateOrderByRecordedAtDesc(
                travelOffer.getOfferPriceProfile().getId(), DEPARTURE_DATE)
        ).thenReturn(Optional.of(latestRecord));

        priceHistoryService.recordPrice(travelOffer);

        verify(priceRecordRepository, never()).save(any());
        verify(offerPriceProfileRepository, never()).save(any());
    }

    @Test
    void shouldRecordChangedPrice() {
        TravelOffer travelOffer = createTravelOffer(PRICE_790);

        OfferPriceProfile profile = travelOffer.getOfferPriceProfile();
        profile.setMinPriceAllTime(PRICE_834);
        profile.setPriceRecordsCount(1L);

        PriceRecord latestRecord = new PriceRecord();
        latestRecord.setPrice(PRICE_834);

        when(priceRecordRepository.findTopByOfferPriceProfileIdAndDepartureDateOrderByRecordedAtDesc(
                profile.getId(), DEPARTURE_DATE)
        ).thenReturn(Optional.of(latestRecord));

        priceHistoryService.recordPrice(travelOffer);

        verify(priceRecordRepository).save(priceRecordCaptor.capture());

        PriceRecord savedRecord = priceRecordCaptor.getValue();

        assertSame(profile, savedRecord.getOfferPriceProfile());
        assertEquals(DEPARTURE_DATE, savedRecord.getDepartureDate());
        assertPriceEquals(PRICE_790, savedRecord.getPrice());

        assertPriceEquals(PRICE_790, profile.getMinPriceAllTime());
        assertEquals(2L, profile.getPriceRecordsCount());

        verify(offerPriceProfileRepository).save(profile);
    }

    private TravelOffer createTravelOffer(BigDecimal price) {
        OfferPriceProfile profile = new OfferPriceProfile();
        profile.setId(1L);
        profile.setPriceRecordsCount(0L);

        TravelOffer travelOffer = new TravelOffer();
        travelOffer.setPrice(price);
        travelOffer.setDepartureDate(DEPARTURE_DATE);
        travelOffer.setOfferPriceProfile(profile);

        return travelOffer;
    }

    private void assertPriceEquals(BigDecimal expected, BigDecimal actual) {
        assertEquals(0, expected.compareTo(actual));
    }

}