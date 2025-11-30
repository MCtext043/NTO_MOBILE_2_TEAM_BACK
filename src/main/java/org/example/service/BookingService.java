package org.example.service;

import org.example.dto.BookingInfoDto;
import org.example.entity.Booking;
import org.example.entity.Employee;
import org.example.entity.Place;
import org.example.repository.BookingRepository;
import org.example.repository.PlaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final PlaceRepository placeRepository;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    @Autowired
    public BookingService(BookingRepository bookingRepository, PlaceRepository placeRepository) {
        this.bookingRepository = bookingRepository;
        this.placeRepository = placeRepository;
    }

    public Map<String, BookingInfoDto> getUserBookings(Employee employee) {
        List<Booking> bookings = bookingRepository.findByEmployee(employee);
        Map<String, BookingInfoDto> bookingsMap = new LinkedHashMap<>();
        
        for (Booking booking : bookings) {
            String dateStr = booking.getDate().format(DATE_FORMATTER);
            bookingsMap.put(dateStr, new BookingInfoDto(
                booking.getId(),
                booking.getPlace().getPlaceName()
            ));
        }
        
        return bookingsMap;
    }

    public Map<String, List<BookingInfoDto>> getAvailablePlaces() {
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusDays(3);
        
        List<Booking> existingBookings = bookingRepository.findBookingsBetweenDates(today, endDate);
        Map<LocalDate, Set<Long>> bookedPlaces = new HashMap<>();
        
        for (Booking booking : existingBookings) {
            LocalDate date = booking.getDate();
            bookedPlaces.computeIfAbsent(date, k -> new HashSet<>()).add(booking.getPlace().getId());
        }
        
        List<Place> allPlaces = placeRepository.findAll();
        Map<String, List<BookingInfoDto>> availablePlacesByDate = new LinkedHashMap<>();
        
        for (int i = 0; i <= 3; i++) {
            LocalDate currentDate = today.plusDays(i);
            String dateStr = currentDate.format(DATE_FORMATTER);
            Set<Long> bookedForDate = bookedPlaces.getOrDefault(currentDate, new HashSet<>());
            
            List<BookingInfoDto> availablePlaces = allPlaces.stream()
                .filter(place -> !bookedForDate.contains(place.getId()))
                .map(place -> new BookingInfoDto(place.getId(), place.getPlaceName()))
                .collect(Collectors.toList());
            
            if (!availablePlaces.isEmpty()) {
                availablePlacesByDate.put(dateStr, availablePlaces);
            }
        }
        
        return availablePlacesByDate;
    }

    @Transactional
    public Booking createBooking(Employee employee, LocalDate date, Long placeId) {
        Place place = placeRepository.findById(placeId)
            .orElseThrow(() -> new IllegalArgumentException("Place not found"));
        
        Optional<Booking> existingBooking = bookingRepository.findByDateAndPlace(date, place);
        if (existingBooking.isPresent()) {
            throw new IllegalStateException("Place already booked for this date");
        }
        
        Booking booking = new Booking(date, place, employee);
        return bookingRepository.save(booking);
    }
}

