package org.springbootFlightBooking.Dao;

import java.util.List;
import java.util.Optional;

import org.springbootFlightBooking.Entity.Booking;
import org.springbootFlightBooking.Entity.Flight;
import org.springbootFlightBooking.repository.BookingRepository;
import org.springbootFlightBooking.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;

@Repository
public class FlightDao {

    @Autowired
    private FlightRepository flightRepository;
    
    @Autowired
    private BookingRepository bookingRepository;

    
    public Page<Flight> getFlightsByPaginationAndSorting(Pageable pageable) {
        return flightRepository.findAll(pageable);
    }

    public Flight addFlight(Flight flight) {
        return flightRepository.save(flight);
    }

    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public Optional<Flight> getFlightById(Integer id) {
        return flightRepository.findById(id);
    }

    public List<Flight> getFlightSourceAndDestination(String source, String destination) {
        return flightRepository.findBySourceIgnoreCaseAndDestinationIgnoreCase(source, destination);
    }

    public List<Flight> getFlightByAirline(String airline) {
        return flightRepository.findByAirlineIgnoreCase(airline);
    }

    
    public Flight updateFlight(Flight flight) {
        if (flightRepository.existsById(flight.getId())) {
            return flightRepository.save(flight);
        }
        return null; 
    }

    @Transactional
    public int deleteFlight(Integer flightId) {

        if (flightId == null) {
            return 0;
        }

        // Check if flight exists
        if (!flightRepository.existsById(flightId)) {
            return 0;
        }

        // Check if bookings exist for this flight
        boolean hasBookings = bookingRepository.existsByFlightId(flightId);
        if (hasBookings) {
            return -1; // cannot delete
        }

        try {
            flightRepository.deleteById(flightId);
            return 1;  // deleted successfully

        } catch (DataAccessException ex) {
            return -2; // DB error
        }
    }



    public boolean isEmpty() {
        return flightRepository.count() == 0;
    }
}
