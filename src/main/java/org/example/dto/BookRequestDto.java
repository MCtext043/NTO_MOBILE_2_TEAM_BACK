package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BookRequestDto {
    @JsonProperty("date")
    private String date;
    
    @JsonProperty("placeID")
    private Long placeID;

    public BookRequestDto() {
    }

    public BookRequestDto(String date, Long placeID) {
        this.date = date;
        this.placeID = placeID;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Long getPlaceID() {
        return placeID;
    }

    public void setPlaceID(Long placeID) {
        this.placeID = placeID;
    }
}

