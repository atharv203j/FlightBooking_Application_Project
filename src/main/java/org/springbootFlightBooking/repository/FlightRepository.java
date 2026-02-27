package org.springbootFlightBooking.repository;

import java.util.List;

import org.springbootFlightBooking.Entity.Flight;
import org.springbootFlightBooking.Entity.Passenger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Integer> {
	
	Page<Flight> findAll(Pageable pageable);

    // Find flights by source and destination (case-insensitive)
    List<Flight> findBySourceIgnoreCaseAndDestinationIgnoreCase(String source, String destination);

    // Find flights by airline name
    List<Flight> findByAirlineIgnoreCase(String airline);
}
