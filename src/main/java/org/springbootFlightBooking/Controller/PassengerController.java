package org.springbootFlightBooking.Controller;

import java.util.List;

import org.springbootFlightBooking.Entity.Flight;
import org.springbootFlightBooking.Entity.Passenger;
import org.springbootFlightBooking.dto.FlightResponseStructure;
import org.springbootFlightBooking.service.PassengerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Passenger")
public class PassengerController {
	
	@Autowired
	private PassengerService passengerService;
	
	
	@PostMapping("/addPassengers")
	public ResponseEntity<FlightResponseStructure<Passenger>> addPassenger(@RequestBody Passenger passenger){
		
		return passengerService.addPassenger(passenger);
	}
	
	@GetMapping("/getAllPassenger")
	public ResponseEntity<FlightResponseStructure<List<Passenger>>> getAllPassenger(){
		
		return passengerService.getAllPassenger();
		
	}
	
	
	@GetMapping("/getPassengerById/{id}")
	public ResponseEntity<FlightResponseStructure<Passenger>> getPassengerById(@PathVariable Integer id){
		
		return passengerService.getPassengerById(id);
	}
	
	@GetMapping("/getPassengerByContactNumber")
	public ResponseEntity<FlightResponseStructure<Passenger>> getPassengerByContactNumber(@PathVariable long contactNumber){
		
		return passengerService.getPassengerByContactNumber(contactNumber);
	
	}
	
	@GetMapping("/updatePassengerInfo/{passenger}")
	public ResponseEntity<FlightResponseStructure<Passenger>> updatePassengerInfo(@PathVariable Passenger passenger){
		return passengerService.updatePassengerInfo(passenger);
	}
	
	@GetMapping("/getPassengerByFlight/{flightId}")
	public ResponseEntity<FlightResponseStructure<List<Passenger>>> getPassengerByFlight(@PathVariable Integer flightId){
		return passengerService.getPassengerByFlight(flightId);
		
	}
	
	@GetMapping("/page/{pageNumber}/size/{pageSize}/sort/{field}")
	 public ResponseEntity<FlightResponseStructure<Page<Passenger>>> 
	 getBookingsByPagination(
	    @PathVariable int pageNumber,@PathVariable int pageSize,@PathVariable String field) {

	     return passengerService.getPassengerByPagination(pageNumber, pageSize, field);
	 }
		  
	
	

}
