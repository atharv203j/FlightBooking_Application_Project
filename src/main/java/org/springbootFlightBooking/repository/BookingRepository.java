package org.springbootFlightBooking.repository;


import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;  // ✅ Correct
import org.springframework.data.domain.PageRequest;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;

import org.springbootFlightBooking.Entity.Booking;
import org.springbootFlightBooking.Entity.Flight;
import org.springbootFlightBooking.Entity.Passenger;
import org.springbootFlightBooking.Entity.Payment;
import org.springbootFlightBooking.Entity.BookingStatus;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
	Page<Booking> findAll(Pageable pageable);

    List<Booking> findByFlight(Flight flight);
    
    boolean existsByFlightId(Integer flightId);
    
    List<Booking> findByArrivedDateTime(LocalDateTime arrivedTime);

    
    List<Booking> findByStatus(BookingStatus status);

    @Query("SELECT p FROM Passenger p WHERE p.booking.id = :bookingId")
    List<Passenger> getPassengersByBookingId(@Param("bookingId") Integer bookingId);


    @Query("SELECT p FROM Payment p WHERE p.booking.id = :bookingId")
    List<Payment> getPaymentsByBookingId(@Param("bookingId") Integer bookingId);
    
    @Modifying
    @Transactional
    @Query("UPDATE Booking b SET b.status = :status WHERE b.id = :bookingId")
    int updateBookingStatus(@Param("bookingId") Integer bookingId,
                            @Param("status") BookingStatus status);
}
