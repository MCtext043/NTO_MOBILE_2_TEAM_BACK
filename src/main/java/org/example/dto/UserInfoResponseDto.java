package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class UserInfoResponseDto {
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("photoUrl")
    private String photoUrl;
    
    @JsonProperty("booking")
    private Map<String, BookingInfoDto> booking;

    public UserInfoResponseDto() {
    }

    public UserInfoResponseDto(String name, String photoUrl, Map<String, BookingInfoDto> booking) {
        this.name = name;
        this.photoUrl = photoUrl;
        this.booking = booking;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }

    public Map<String, BookingInfoDto> getBooking() {
        return booking;
    }

    public void setBooking(Map<String, BookingInfoDto> booking) {
        this.booking = booking;
    }
}

