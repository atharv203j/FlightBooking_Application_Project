package org.springbootFlightBooking.service;

import java.util.List;
import java.util.Optional;

import org.springbootFlightBooking.Dao.PaymentDao;
import org.springbootFlightBooking.Entity.Passenger;
import org.springbootFlightBooking.Entity.Payment;
import org.springbootFlightBooking.Entity.PaymentMode;
import org.springbootFlightBooking.Entity.PaymentStatus;
import org.springbootFlightBooking.dto.FlightResponseStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
	
	@Autowired
	private PaymentDao paymentDao;
	
	public ResponseEntity<FlightResponseStructure<Payment>> recordPayment(Payment payment){
		
		FlightResponseStructure<Payment> response=new FlightResponseStructure<>();
		
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setData(paymentDao.recordPayment(payment));
		response.setName("The Payment Record is added successfully...");
		return new ResponseEntity<>(response,HttpStatus.CREATED);
		
	}
	
	public ResponseEntity<FlightResponseStructure<List<Payment>>> getAllPayments(){
		
		FlightResponseStructure<List<Payment>> response=new FlightResponseStructure<>();
		
		if(paymentDao.isEmpty()) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setData(null);
			response.setName("The Payment Record Not Found...");
		}
		
		response.setStatusCode(HttpStatus.FOUND.value());
		response.setData(paymentDao.getAllPayments());
		response.setName("The Payment Record Found...");
		
		return new ResponseEntity<>(response,HttpStatus.FOUND);
	}
	
	public ResponseEntity<FlightResponseStructure<Payment>> getPaymentById(Integer id) {
	    FlightResponseStructure<Payment> response = new FlightResponseStructure<>();

	    Optional<Payment> opt = paymentDao.getPaymentById(id);

	    if (opt.isPresent()) {
	        response.setStatusCode(HttpStatus.FOUND.value());
	        response.setData(opt.get());
	        response.setName("The Payment By Id is found...");
	        return new ResponseEntity<>(response, HttpStatus.FOUND); // RETURN HERE
	    }

	    // This only executes if payment not found
	    response.setStatusCode(HttpStatus.NOT_FOUND.value());
	    response.setData(null);
	    response.setName("The Payment Id not Found...");
	    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	}
	
	public ResponseEntity<FlightResponseStructure<List<Payment>>> getPaymentByStatus(PaymentStatus status){
		
		FlightResponseStructure<List<Payment>> response=new FlightResponseStructure<>();
		
		if(paymentDao.isEmpty()) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setData(null);
			response.setName("The data not found...");
		}
		
		response.setStatusCode(HttpStatus.FOUND.value());
		response.setData(paymentDao.getPaymentByStatus(status));
		response.setName("The data Found...");
		
		return new ResponseEntity<>(response,HttpStatus.FOUND);
		
		
	}
	
	public ResponseEntity<FlightResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(PaymentMode mode) {
	    FlightResponseStructure<List<Payment>> response = new FlightResponseStructure<>();

	    List<Payment> payments = paymentDao.getPaymentByModeOfTransaction(mode);

	    if (payments == null || payments.isEmpty()) {
	        response.setStatusCode(HttpStatus.NOT_FOUND.value());
	        response.setData(null);
	        response.setName("No payment found for mode: " + mode);
	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }

	    response.setStatusCode(HttpStatus.FOUND.value());
	    response.setData(payments);
	    response.setName("Payments found for mode: " + mode);
	    return new ResponseEntity<>(response, HttpStatus.FOUND);
	}
	
	public ResponseEntity<FlightResponseStructure<List<Payment>>> getPaymentByBooking(Integer bookingId){
		FlightResponseStructure<List<Payment>> response=new FlightResponseStructure<>();
		List<Payment> booking = paymentDao.getPaymentByBooking(bookingId);
		
		if(booking==null||booking.isEmpty()) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
	        response.setData(null);
	        response.setName("No payment found for bookingId: " + bookingId);
	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
			
		}
		response.setStatusCode(HttpStatus.FOUND.value());
	    response.setData(booking);
	    response.setName("Payments found for bookingId: " + bookingId);
	    return new ResponseEntity<>(response, HttpStatus.FOUND);
		
		
		
	}
	
	public ResponseEntity<FlightResponseStructure<Payment>> updatePaymentStatus(Integer paymentId, PaymentStatus status) {

	    FlightResponseStructure<Payment> response = new FlightResponseStructure<>();

	    Payment updatedPayment = paymentDao.updatePaymentStatus(paymentId, status);

	    if (updatedPayment == null) {
	        response.setStatusCode(HttpStatus.NOT_FOUND.value());
	        response.setData(null);
	        response.setName("Payment not found for id: " + paymentId);
	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }

	    response.setStatusCode(HttpStatus.OK.value());
	    response.setData(updatedPayment);
	    response.setName("Payment status updated successfully for id: " + paymentId);

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}

	public ResponseEntity<FlightResponseStructure<List<Payment>>> getPaymentByAmountGreaterThan(Double amount){
		
		FlightResponseStructure<List<Payment>> response=new FlightResponseStructure<>();
		
		 List<Payment>payment = paymentDao.getPaymentByAmountGreaterThan(amount);

	
		if(payment.isEmpty()) {
			
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setData(null);
			response.setName("The data not Found..");
			
			
		}
		
		
		response.setStatusCode(HttpStatus.FOUND.value());
		response.setData(payment);
		response.setName("The data  is found...");
		
		return new ResponseEntity<>(response,HttpStatus.FOUND);
	}
	
	  public ResponseEntity<FlightResponseStructure<Page<Payment>>> getPaymentByPagination(
	            int pageNumber, int pageSize, String field) {

	        FlightResponseStructure<Page<Payment>> response = new FlightResponseStructure<>();

	        Page<Payment> page = paymentDao. getPaymentByPaginationAndSorting(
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
