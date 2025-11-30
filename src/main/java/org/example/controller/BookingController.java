package org.example.controller;

import org.example.dto.BookRequestDto;
import org.example.dto.BookingInfoDto;
import org.example.dto.UserInfoResponseDto;
import org.example.entity.Booking;
import org.example.entity.Employee;
import org.example.service.BookingService;
import org.example.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class BookingController {
    private final EmployeeService employeeService;
    private final BookingService bookingService;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    @Autowired
    public BookingController(EmployeeService employeeService, BookingService bookingService) {
        this.employeeService = employeeService;
        this.bookingService = bookingService;
    }

    @GetMapping("/{code}/auth")
    public ResponseEntity<?> auth(@PathVariable String code) {
        if (code == null || code.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Optional<Employee> employee = employeeService.findByCode(code);
        if (employee.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        return ResponseEntity.ok().build();
    }

    @GetMapping("/{code}/info")
    public ResponseEntity<?> getUserInfo(@PathVariable String code) {
        if (code == null || code.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Optional<Employee> employeeOpt = employeeService.findByCode(code);
        if (employeeOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Employee employee = employeeOpt.get();
        Map<String, BookingInfoDto> bookings = bookingService.getUserBookings(employee);

        UserInfoResponseDto response = new UserInfoResponseDto(
            employee.getName(),
            employee.getPhotoUrl(),
            bookings
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{code}/booking")
    public ResponseEntity<?> getAvailablePlaces(@PathVariable String code) {
        if (code == null || code.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Optional<Employee> employee = employeeService.findByCode(code);
        if (employee.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Map<String, List<BookingInfoDto>> availablePlaces = bookingService.getAvailablePlaces();

        return ResponseEntity.ok(availablePlaces);
    }

    @PostMapping("/{code}/book")
    public ResponseEntity<?> createBooking(
            @PathVariable String code,
            @RequestBody BookRequestDto request) {
        if (code == null || code.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        if (request == null || request.getDate() == null || request.getPlaceID() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Optional<Employee> employeeOpt = employeeService.findByCode(code);
        if (employeeOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Employee employee = employeeOpt.get();

        try {
            LocalDate date = LocalDate.parse(request.getDate(), DATE_FORMATTER);
            
            try {
                Booking booking = bookingService.createBooking(employee, date, request.getPlaceID());
                return ResponseEntity.status(HttpStatus.CREATED).build();
            } catch (IllegalStateException e) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            } catch (IllegalArgumentException e) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
        } catch (DateTimeParseException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}

