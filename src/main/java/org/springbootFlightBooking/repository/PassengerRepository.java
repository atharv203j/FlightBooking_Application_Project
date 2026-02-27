package org.springbootFlightBooking.repository;

import java.util.List;

import org.springbootFlightBooking.Entity.Passenger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger, Integer> {

    Page<Passenger> findAll(Pageable pageable);

    // Get passengers by Flight ID (JPQL)
    @Query("SELECT p FROM Passenger p WHERE p.flight.id = ?1")
    List<Passenger> findByFlightId(Integer flightId);

    // Get passengers by Booking ID (JPQL)
    @Query("SELECT p FROM Passenger p WHERE p.booking.id = ?1")
    List<Passenger> findByBookingId(Integer bookingId);

    // Get passenger by contact number
    Passenger findByContactNumber(long contactNumber);
}
