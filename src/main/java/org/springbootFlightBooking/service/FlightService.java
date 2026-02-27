package org.springbootFlightBooking.service;

import java.util.List;
import java.util.Optional;

import org.springbootFlightBooking.Dao.FlightDao;
import org.springbootFlightBooking.Entity.Booking;
import org.springbootFlightBooking.Entity.Flight;
import org.springbootFlightBooking.dto.FlightResponseStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.*;
import org.springframework.stereotype.Service;

@Service
public class FlightService {

    @Autowired
    private FlightDao flightdao;

    public ResponseEntity<FlightResponseStructure<Flight>> addFlight(Flight flight) {

        FlightResponseStructure<Flight> response = new FlightResponseStructure<>();
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setData(flightdao.addFlight(flight));
        response.setName("Flight added successfully");

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    public ResponseEntity<FlightResponseStructure<List<Flight>>> getAllFlight() {

        FlightResponseStructure<List<Flight>> response = new FlightResponseStructure<>();

        if (flightdao.isEmpty()) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setName("No flights available");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        response.setStatusCode(HttpStatus.OK.value());
        response.setData(flightdao.getAllFlights());
        response.setName("Flights retrieved successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public ResponseEntity<FlightResponseStructure<Flight>> getFlightById(Integer id) {

        FlightResponseStructure<Flight> response = new FlightResponseStructure<>();
        Optional<Flight> opt = flightdao.getFlightById(id);

        if (opt.isPresent()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setData(opt.get());
            response.setName("Flight found");
            return new ResponseEntity<>(response, HttpStatus.OK);
        }

        response.setStatusCode(HttpStatus.NOT_FOUND.value());
        response.setData(null);
        response.setName("Flight ID not found");
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<FlightResponseStructure<List<Flight>>> getFlightBySourceAndDestination(String source, String destination) {

        FlightResponseStructure<List<Flight>> response = new FlightResponseStructure<>();
        List<Flight> flights = flightdao.getFlightSourceAndDestination(source, destination);

        if (flights.isEmpty()) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setData(null);
            response.setName("No flights found from " + source + " to " + destination);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        response.setStatusCode(HttpStatus.OK.value());
        response.setData(flights);
        response.setName("Flights retrieved successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    public ResponseEntity<FlightResponseStructure<List<Flight>>> getFlightByAirline(String airline) {

        FlightResponseStructure<List<Flight>> response = new FlightResponseStructure<>();

        List<Flight> flights = flightdao.getFlightByAirline(airline);

        if (flights.isEmpty()) {
            response.setStatusCode(404);
            response.setName("No flights found for airline: " + airline);
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        response.setStatusCode(200);
        response.setName("Flights found for airline: " + airline);
        response.setData(flights);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    public ResponseEntity<FlightResponseStructure<Flight>> updateFlight(Flight flight) {

        FlightResponseStructure<Flight> response = new FlightResponseStructure<>();

               Flight updatedFlight = flightdao.updateFlight(flight);

        if (updatedFlight == null) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setName("Flight with ID " + flight.getId() + " not found.");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        response.setStatusCode(HttpStatus.OK.value());
        response.setName("Flight updated successfully.");
        response.setData(updatedFlight);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    public ResponseEntity<FlightResponseStructure<String>> deleteFlight(Integer id) {

        FlightResponseStructure<String> response = new FlightResponseStructure<>();
        int result = flightdao.deleteFlight(id);

        switch (result) {
            case 1:
                response.setStatusCode(HttpStatus.OK.value());
                response.setName("Success");
                response.setData("Flight with ID " + id + " deleted successfully.");
                return ResponseEntity.ok(response);

            case 0:
                response.setStatusCode(HttpStatus.NOT_FOUND.value());
                response.setName("Not Found");
                response.setData("Flight with ID " + id + " does not exist.");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);

            case -1:
                response.setStatusCode(HttpStatus.CONFLICT.value());
                response.setName("Cannot Delete");
                response.setData("Flight has bookings and cannot be deleted.");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(response);

            case -2:
                response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
                response.setName("Database Error");
                response.setData("Something went wrong while deleting the flight.");
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);

            default:
                response.setStatusCode(HttpStatus.BAD_REQUEST.value());
                response.setName("Unknown Error");
                response.setData("Unexpected error occurred.");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
    
    public ResponseEntity<FlightResponseStructure<Page<Flight>>> getFlightByPagination(
            int pageNumber, int pageSize, String field) {

        FlightResponseStructure<Page<Flight>> response = new FlightResponseStructure<>();

        Page<Flight> page = flightdao. getFlightsByPaginationAndSorting(
                PageRequest.of(pageNumber, pageSize, Sort.by(field).descending())
        );

        if (page.hasContent()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setName("Bookings retrieved successfully");
            response.setData(page);
        } else {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setName("No bookings found");
            response.setData(null);
        }

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    
    

    
}
