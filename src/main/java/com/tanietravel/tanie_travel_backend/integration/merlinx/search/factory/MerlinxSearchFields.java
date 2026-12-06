package com.tanietravel.tanie_travel_backend.integration.merlinx.search.factory;

import java.util.List;

public final class MerlinxSearchFields {

    private MerlinxSearchFields() {
    }

    public static final List<String> ORDER_BY_TOTAL_PRICE =
            List.of("Base.Price.Total");
    public static final List<String> OFFER_FIELDS = List.of(
            "Base.OfferId",
            "Base.ObjectId",
            "Base.Operator",
            "Base.OperatorDesc",
            "Base.Price",
            "Base.Availability",
            "Base.StartDate",
            "Base.ReturnDate",
            "Base.NightsBeforeReturn",
            "Base.DepartureLocation",
            "Base.DestinationLocation",
            "Base.XCountry",
            "Base.XRegion",
            "Base.XCity",

            "Accommodation.Name",
            "Accommodation.Category",
            "Accommodation.Rating",
            "Accommodation.Room",
            "Accommodation.Service",
            "Accommodation.XService",
            "Accommodation.XCode",
            "Accommodation.Location",
            "Accommodation.AvailableRoomsCount",
            "Accommodation.ThumbUrl",

            "Transport.Flight"
    );
}