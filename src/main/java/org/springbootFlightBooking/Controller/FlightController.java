package org.springbootFlightBooking.Controller;

import java.util.List;

import org.springbootFlightBooking.Entity.Booking;
import org.springbootFlightBooking.Entity.Flight;
import org.springbootFlightBooking.dto.FlightResponseStructure;
import org.springbootFlightBooking.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/FlightBooking")
public class FlightController {
    
    @Autowired
    private FlightService flightService;
    
    @PostMapping("/flights")
    public ResponseEntity<FlightResponseStructure<Flight>> addFlight(@RequestBody Flight flight) {        
        return flightService.addFlight(flight);
    }
    
    @GetMapping("/allFlights")
    public ResponseEntity<FlightResponseStructure<List<Flight>>> getAllFlights(){
    	
    	return flightService.getAllFlight();
    }
    
    @GetMapping("/getById/{id}")
    public ResponseEntity<FlightResponseStructure<Flight>> getFlightById(@PathVariable Integer id) {
    	
        return flightService.getFlightById(id);
    }
    
    @GetMapping("/getBySourceAndDestination/{source}/{destination}")
    public ResponseEntity<FlightResponseStructure<List<Flight>>> getFlightSourceAndDestination(
            @PathVariable String source, @PathVariable String destination) {
        
        return flightService.getFlightBySourceAndDestination(source, destination);
    }
    
    @GetMapping("/getFlightByAirline/{airline}")
    public ResponseEntity<FlightResponseStructure<List<Flight>>> getFlightByAirline(@PathVariable String airline) {
        return flightService.getFlightByAirline(airline);
    }
    
    @PutMapping("/updateFlight")
    public ResponseEntity<FlightResponseStructure<Flight>> updateFlight(@RequestBody Flight flight) {

        return flightService.updateFlight(flight);
    }  
    
    @DeleteMapping("/deleteFlight/{id}")
    public ResponseEntity<FlightResponseStructure<String>> deleteFlight(@PathVariable Integer id) {
        return flightService.deleteFlight(id);
    }

    
    @GetMapping("/page/{pageNumber}/size/{pageSize}/sort/{field}")
	 public ResponseEntity<FlightResponseStructure<Page<Flight>>> 
	 getBookingsByPagination(
	         @PathVariable int pageNumber,
	         @PathVariable int pageSize,
	         @PathVariable String field) {

	     return flightService.getFlightByPagination(pageNumber, pageSize, field);
	 }
		  

    
   }
