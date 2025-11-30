package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public class AvailablePlacesResponseDto {
    @JsonProperty
    private Map<String, List<BookingInfoDto>> placesByDate;

    public AvailablePlacesResponseDto() {
    }

    public AvailablePlacesResponseDto(Map<String, List<BookingInfoDto>> placesByDate) {
        this.placesByDate = placesByDate;
    }

    public Map<String, List<BookingInfoDto>> getPlacesByDate() {
        return placesByDate;
    }

    public void setPlacesByDate(Map<String, List<BookingInfoDto>> placesByDate) {
        this.placesByDate = placesByDate;
    }
}

