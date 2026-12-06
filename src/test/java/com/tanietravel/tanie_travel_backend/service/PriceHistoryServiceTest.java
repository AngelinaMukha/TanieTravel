package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.entity.PriceRecord;
import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PriceHistoryServiceTest {

    private static final BigDecimal PRICE_834 = new BigDecimal("834.00");
    private static final BigDecimal PRICE_790 = new BigDecimal("790.00");

    @Mock
    private PriceRecordRepository priceRecordRepository;

    @Mock
    private TravelOfferRepository travelOfferRepository;

    @InjectMocks
    private PriceHistoryService priceHistoryService;

    @Captor
    private ArgumentCaptor<PriceRecord> priceRecordCaptor;

    @Test
    void shouldRecordInitialPrice() {
        TravelOffer travelOffer = createTravelOffer(PRICE_834);
        priceHistoryService.recordIfChanged(travelOffer, null);

        verify(priceRecordRepository).save(priceRecordCaptor.capture());

        PriceRecord savedRecord = priceRecordCaptor.getValue();

        assertSame(travelOffer, savedRecord.getTravelOffer());
        assertPriceEquals(PRICE_834, savedRecord.getPrice());
    }

    @Test
    void shouldNotRecordSamePrice() {
        TravelOffer travelOffer = createTravelOffer(PRICE_834);
        priceHistoryService.recordIfChanged(travelOffer, new BigDecimal("834.0"));

        verify(priceRecordRepository, never()).save(any());
    }

    @Test
    void shouldRecordChangedPrice() {
        TravelOffer travelOffer = createTravelOffer(PRICE_790);
        priceHistoryService.recordIfChanged(travelOffer, PRICE_834);

        verify(priceRecordRepository).save(priceRecordCaptor.capture());

        PriceRecord savedRecord = priceRecordCaptor.getValue();

        assertPriceEquals(PRICE_790, savedRecord.getPrice());
    }

    private TravelOffer createTravelOffer(BigDecimal price) {
        TravelOffer travelOffer = new TravelOffer();
        travelOffer.setPrice(price);

        return travelOffer;
    }

    private void assertPriceEquals(BigDecimal expected, BigDecimal actual) {
        assertEquals(0, expected.compareTo(actual));
    }

}