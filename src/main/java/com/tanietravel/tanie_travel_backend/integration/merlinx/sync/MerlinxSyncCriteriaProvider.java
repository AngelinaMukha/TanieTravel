package com.tanietravel.tanie_travel_backend.integration.merlinx.sync;

import com.tanietravel.tanie_travel_backend.integration.merlinx.search.factory.MerlinxSearchCriteria;
import com.tanietravel.tanie_travel_backend.integration.merlinx.sync.model.MerlinxSyncDestination;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class MerlinxSyncCriteriaProvider {

    private static final String WARSAW_ID = "0x576172737a617761";

    private static final int ADULTS = 2;
    private static final int CHILDREN = 0;

    private static final int NIGHTS_MIN = 7;
    private static final int NIGHTS_MAX = 14;

    private static final int WINDOW_DAYS = 30;
    private static final int WINDOW_COUNT = 3;

    private static final String CURRENCY = "PLN";

    private static final List<MerlinxSyncDestination> DESTINATIONS = List.of(
            new MerlinxSyncDestination("11_64", "Hurghada"),
            new MerlinxSyncDestination("11_154", "Sharm El Sheikh"),
            new MerlinxSyncDestination("39_14", "Antalya"),
            new MerlinxSyncDestination("39_3", "Alanya")
    );

    public List<MerlinxSearchCriteria> getCriteria() {
        List<MerlinxSearchCriteria> criteriaList = new ArrayList<>();

        LocalDate today = LocalDate.now();

        for (MerlinxSyncDestination destination : DESTINATIONS) {
            addDestinationCriteria(criteriaList, destination, today);
        }

        return criteriaList;
    }

    private void addDestinationCriteria(List<MerlinxSearchCriteria> criteriaList, MerlinxSyncDestination destination, LocalDate startDate) {
        for (int i = 0; i < WINDOW_COUNT; i++) {

            LocalDate departureFrom = startDate.plusDays((long) i * WINDOW_DAYS);
            LocalDate departureTo = departureFrom.plusDays(WINDOW_DAYS - 1);

            criteriaList.add(new MerlinxSearchCriteria(
                    departureFrom,
                    departureTo,
                    ADULTS,
                    CHILDREN,
                    null,
                    null,
                    CURRENCY,
                    null,
                    WARSAW_ID,
                    destination.id(),
                    NIGHTS_MIN,
                    NIGHTS_MAX
            ));
        }
    }
}