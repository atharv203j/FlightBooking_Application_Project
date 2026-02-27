package org.springbootFlightBooking.Controller;

import java.util.List;

import org.springbootFlightBooking.Entity.Passenger;
import org.springbootFlightBooking.Entity.Payment;
import org.springbootFlightBooking.Entity.PaymentMode;
import org.springbootFlightBooking.Entity.PaymentStatus;
import org.springbootFlightBooking.dto.FlightResponseStructure;
import org.springbootFlightBooking.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Payment")
public class PaymentController {
	
	@Autowired
	private PaymentService paymentService;
	
	@PostMapping("/recordPayment")
	public ResponseEntity<FlightResponseStructure<Payment>> recordPayment(@RequestBody Payment payment){
		
		return paymentService.recordPayment(payment);
		
	}
	
	@GetMapping("/getAllPayment")
	public ResponseEntity<FlightResponseStructure<List<Payment>>> getAllPayments(){
		return paymentService.getAllPayments();
	}
	
	@GetMapping("/getPaymentById/{id}")
	public ResponseEntity<FlightResponseStructure<Payment>> getPaymentById(@PathVariable Integer id){
		return paymentService.getPaymentById(id);
	}
	
	@GetMapping("/getPaymentByStatus/{status}")
	public ResponseEntity<FlightResponseStructure<List<Payment>>> getPaymentByStatus(@PathVariable PaymentStatus status){
		return paymentService.getPaymentByStatus(status);
	}
	
	@GetMapping("/getPaymentByModeOfTransaction/{mode}")
	public ResponseEntity<FlightResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(@PathVariable PaymentMode mode){
		return paymentService.getPaymentByModeOfTransaction(mode);
	}
	
	@GetMapping("/getPaymentByBooking/{bookingId}")
	public ResponseEntity<FlightResponseStructure<List<Payment>>> getPaymentByBooking(@PathVariable Integer bookingId){
		return paymentService.getPaymentByBooking(bookingId);
	}
	
	@PutMapping("/updatePaymentStatus/{paymentId}/{status}")
	public ResponseEntity<FlightResponseStructure<Payment>> updatePaymentStatus(@PathVariable Integer paymentId,@PathVariable PaymentStatus status){
		return paymentService.updatePaymentStatus(paymentId, status);
	}
	
	@GetMapping("/getPaymentByAmountGreaterThan/{amount}")
	public ResponseEntity<FlightResponseStructure<List<Payment>>> getPaymentByAmountGreaterThan(@PathVariable Double amount){
		return paymentService.getPaymentByAmountGreaterThan(amount);
	}
	
	@GetMapping("/page/{pageNumber}/size/{pageSize}/sort/{field}")
	 public ResponseEntity<FlightResponseStructure<Page<Payment>>> 
	 getBookingsByPagination(
	         @PathVariable int pageNumber,
	         @PathVariable int pageSize,
	         @PathVariable String field) {

	     return paymentService.getPaymentByPagination(pageNumber, pageSize, field);
	 }
		  
	
	

}
