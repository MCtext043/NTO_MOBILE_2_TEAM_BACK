package org.example.repository;

import org.example.entity.Booking;
import org.example.entity.Employee;
import org.example.entity.Place;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByEmployee(Employee employee);
    
    List<Booking> findByDate(LocalDate date);
    
    Optional<Booking> findByDateAndPlace(LocalDate date, Place place);
    
    @Query("SELECT b FROM Booking b WHERE b.date BETWEEN :startDate AND :endDate")
    List<Booking> findBookingsBetweenDates(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}

