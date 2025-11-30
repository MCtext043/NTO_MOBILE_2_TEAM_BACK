package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BookingInfoDto {
    @JsonProperty("id")
    private Long id;
    
    @JsonProperty("place")
    private String place;

    public BookingInfoDto() {
    }

    public BookingInfoDto(Long id, String place) {
        this.id = id;
        this.place = place;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }
}

