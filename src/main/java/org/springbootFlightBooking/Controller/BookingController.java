package org.springbootFlightBooking.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springbootFlightBooking.Entity.Booking;
import org.springbootFlightBooking.Entity.Flight;
import org.springbootFlightBooking.Entity.Passenger;
import org.springbootFlightBooking.Entity.Payment;
import org.springbootFlightBooking.dto.FlightResponseStructure;
import org.springbootFlightBooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//import jsp.springboot.dto.ResponseStructure;
//import jsp.springboot.entity.springboot;

@RestController
@RequestMapping("/booking")
public class BookingController {
	
	@Autowired
	private BookingService bookingService;
	
	 @PostMapping("/createBooking")
	    public ResponseEntity<FlightResponseStructure<Booking>> createBooking(@RequestBody Booking booking) {
	        return bookingService.createBooking(booking);
	    }	
	
	 @GetMapping("/getAllBookings")
	 public ResponseEntity<FlightResponseStructure<List<Booking>>> getAllBookings() {
	     return bookingService.getAllBookings();
	 }
	
	 @GetMapping("/getBookingById/{id}")
	 public ResponseEntity<FlightResponseStructure<Booking>> getBookingFlightById(@PathVariable Integer id){
		 
		 
		return bookingService.getBookingById(id);
	 }
	 
	 @GetMapping("/getBookingByFlight/{flight}")
	 public ResponseEntity<FlightResponseStructure<List<Booking>>> getBookingByFlight(@PathVariable Flight flight){
		 
		 return bookingService.getBookingByFlight(flight);
	 }
	 
	 @GetMapping("/getBookingByDate/{arrivalTime}")
	 public ResponseEntity<FlightResponseStructure<List<Booking>>> getBookingByDate(@PathVariable LocalDateTime arrivalTime){
		 
		 return bookingService.getBookingByDate(arrivalTime);
	 }
	 
	 
	 @GetMapping("/getBookingStatus/{status}")
	 public ResponseEntity<FlightResponseStructure<List<Booking>>> getBookingByStatus(@PathVariable String status){
		 
		 return bookingService.getBookingByStatus(status);
	 }
	 
	 
	 @GetMapping("/getPassengerFromBookingId/{bookingId}")
	 public  ResponseEntity<FlightResponseStructure<List<Passenger>>> getAllPassengerFromBookingId(@PathVariable Integer bookingId){
		 
		 return bookingService.getAllPassengersFromBooking(bookingId);
	 }
		 
	 
	 @GetMapping("/getPaymentDetailsFromBooking/{bookingId}")
	 public ResponseEntity<FlightResponseStructure<List<Payment>>>getPaymentDetailsFromBooking(@PathVariable Integer bookingId){
		 return bookingService.getpaymentDetailsFromBooking(bookingId);
	 }
	 
	 @DeleteMapping("/delete/{id}")
	    public ResponseEntity<FlightResponseStructure<String>> deleteBooking(@PathVariable Integer id) {
	        return bookingService.deleteBooking(id);
	    }
		 
	 
	 @GetMapping("/page/{pageNumber}/size/{pageSize}/sort/{field}")
	 public ResponseEntity<FlightResponseStructure<Page<Booking>>> 
	 getBookingsByPagination(
	         @PathVariable int pageNumber,
	         @PathVariable int pageSize,
	         @PathVariable String field) {

	     return bookingService.getBookingByPagination(pageNumber, pageSize, field);
	 }
		  
	 
}
