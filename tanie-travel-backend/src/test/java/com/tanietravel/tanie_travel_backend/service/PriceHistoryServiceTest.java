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
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PriceHistoryServiceTest {

    private static final BigDecimal PRICE_834 = new BigDecimal("834.00");
    private static final BigDecimal PRICE_790 = new BigDecimal("790.00");
    private static final BigDecimal PRICE_750 = new BigDecimal("750.00");
    private static final LocalDate DEPARTURE_DATE = LocalDate.of(2027, 1, 15);
    private static final LocalDateTime RECORDED_AT = LocalDateTime.of(2026, 12, 1, 12, 0);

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
        OfferPriceProfile profile = travelOffer.getOfferPriceProfile();

        when(priceRecordRepository.findByOfferPriceProfileIdAndDepartureDate(
                profile.getId(), DEPARTURE_DATE)
        ).thenReturn(Optional.empty());

        priceHistoryService.recordPrice(travelOffer);

        verify(priceRecordRepository).save(priceRecordCaptor.capture());

        PriceRecord savedRecord = priceRecordCaptor.getValue();

        assertNull(savedRecord.getId());
        assertSame(profile, savedRecord.getOfferPriceProfile());
        assertEquals(DEPARTURE_DATE, savedRecord.getDepartureDate());
        assertNotNull(savedRecord.getRecordedAt());
        assertPriceEquals(PRICE_834, savedRecord.getPrice());

        assertPriceEquals(PRICE_834, profile.getMinPriceAllTime());
        assertEquals(1L, profile.getPriceRecordsCount());

        verify(offerPriceProfileRepository).save(profile);
    }

    @Test
    void shouldNotRecordSamePrice() {
        TravelOffer travelOffer = createTravelOffer(PRICE_834);
        OfferPriceProfile profile = travelOffer.getOfferPriceProfile();
        profile.setMinPriceAllTime(PRICE_834);
        profile.setPriceRecordsCount(1L);

        PriceRecord cheapestRecord = createPriceRecord(profile, new BigDecimal("834.0"));

        when(priceRecordRepository.findByOfferPriceProfileIdAndDepartureDate(
                profile.getId(), DEPARTURE_DATE)
        ).thenReturn(Optional.of(cheapestRecord));

        priceHistoryService.recordPrice(travelOffer);

        verify(priceRecordRepository, never()).save(any());
        verify(offerPriceProfileRepository, never()).save(any());

        assertPriceEquals(PRICE_834, cheapestRecord.getPrice());
        assertEquals(RECORDED_AT, cheapestRecord.getRecordedAt());
        assertPriceEquals(PRICE_834, profile.getMinPriceAllTime());
        assertEquals(1L, profile.getPriceRecordsCount());
    }

    @Test
    void shouldNotRecordHigherPrice() {
        TravelOffer travelOffer = createTravelOffer(PRICE_834);
        OfferPriceProfile profile = travelOffer.getOfferPriceProfile();
        profile.setMinPriceAllTime(PRICE_790);
        profile.setPriceRecordsCount(1L);

        PriceRecord cheapestRecord = createPriceRecord(profile, PRICE_790);

        when(priceRecordRepository.findByOfferPriceProfileIdAndDepartureDate(
                profile.getId(), DEPARTURE_DATE)
        ).thenReturn(Optional.of(cheapestRecord));

        priceHistoryService.recordPrice(travelOffer);

        verify(priceRecordRepository, never()).save(any());
        verify(offerPriceProfileRepository, never()).save(any());

        assertPriceEquals(PRICE_790, cheapestRecord.getPrice());
        assertEquals(RECORDED_AT, cheapestRecord.getRecordedAt());
        assertPriceEquals(PRICE_790, profile.getMinPriceAllTime());
        assertEquals(1L, profile.getPriceRecordsCount());
    }

    @Test
    void shouldUpdateRecordWithLowerPrice() {
        TravelOffer travelOffer = createTravelOffer(PRICE_790);
        OfferPriceProfile profile = travelOffer.getOfferPriceProfile();
        profile.setMinPriceAllTime(PRICE_834);
        profile.setPriceRecordsCount(1L);

        PriceRecord cheapestRecord = createPriceRecord(profile, PRICE_834);

        when(priceRecordRepository.findByOfferPriceProfileIdAndDepartureDate(
                profile.getId(), DEPARTURE_DATE)
        ).thenReturn(Optional.of(cheapestRecord));

        priceHistoryService.recordPrice(travelOffer);

        verify(priceRecordRepository).save(priceRecordCaptor.capture());

        PriceRecord savedRecord = priceRecordCaptor.getValue();

        assertSame(cheapestRecord, savedRecord);
        assertEquals(1L, savedRecord.getId());
        assertSame(profile, savedRecord.getOfferPriceProfile());
        assertEquals(DEPARTURE_DATE, savedRecord.getDepartureDate());
        assertPriceEquals(PRICE_790, savedRecord.getPrice());
        assertTrue(savedRecord.getRecordedAt().isAfter(RECORDED_AT));

        assertPriceEquals(PRICE_790, profile.getMinPriceAllTime());
        assertEquals(1L, profile.getPriceRecordsCount());

        verify(offerPriceProfileRepository).save(profile);
    }

    @Test
    void shouldUpdateLowerPriceWithoutChangingProfileMinimum() {
        TravelOffer travelOffer = createTravelOffer(PRICE_790);
        OfferPriceProfile profile = travelOffer.getOfferPriceProfile();
        profile.setMinPriceAllTime(PRICE_750);
        profile.setPriceRecordsCount(2L);

        PriceRecord cheapestRecord = createPriceRecord(profile, PRICE_834);

        when(priceRecordRepository.findByOfferPriceProfileIdAndDepartureDate(
                profile.getId(), DEPARTURE_DATE)
        ).thenReturn(Optional.of(cheapestRecord));

        priceHistoryService.recordPrice(travelOffer);

        verify(priceRecordRepository).save(cheapestRecord);

        assertPriceEquals(PRICE_790, cheapestRecord.getPrice());
        assertTrue(cheapestRecord.getRecordedAt().isAfter(RECORDED_AT));
        assertPriceEquals(PRICE_750, profile.getMinPriceAllTime());
        assertEquals(2L, profile.getPriceRecordsCount());

        verify(offerPriceProfileRepository).save(profile);
    }

    @Test
    void shouldRecordPriceForNewDepartureDate() {
        TravelOffer travelOffer = createTravelOffer(PRICE_834);
        OfferPriceProfile profile = travelOffer.getOfferPriceProfile();
        profile.setMinPriceAllTime(PRICE_790);
        profile.setPriceRecordsCount(1L);

        when(priceRecordRepository.findByOfferPriceProfileIdAndDepartureDate(
                profile.getId(), DEPARTURE_DATE)
        ).thenReturn(Optional.empty());

        priceHistoryService.recordPrice(travelOffer);

        verify(priceRecordRepository).save(priceRecordCaptor.capture());

        PriceRecord savedRecord = priceRecordCaptor.getValue();

        assertNull(savedRecord.getId());
        assertSame(profile, savedRecord.getOfferPriceProfile());
        assertEquals(DEPARTURE_DATE, savedRecord.getDepartureDate());
        assertNotNull(savedRecord.getRecordedAt());
        assertPriceEquals(PRICE_834, savedRecord.getPrice());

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

    private PriceRecord createPriceRecord(OfferPriceProfile profile, BigDecimal price) {
        PriceRecord priceRecord = new PriceRecord();
        priceRecord.setId(1L);
        priceRecord.setOfferPriceProfile(profile);
        priceRecord.setDepartureDate(DEPARTURE_DATE);
        priceRecord.setPrice(price);
        priceRecord.setRecordedAt(RECORDED_AT);

        return priceRecord;
    }

    private void assertPriceEquals(BigDecimal expected, BigDecimal actual) {
        assertEquals(0, expected.compareTo(actual));
    }

}