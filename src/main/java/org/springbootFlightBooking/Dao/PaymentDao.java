package org.springbootFlightBooking.Dao;


import java.util.List;
import java.util.Optional;

import org.springbootFlightBooking.repository.PaymentRepository;
import org.springbootFlightBooking.Entity.Passenger;
import org.springbootFlightBooking.Entity.Payment;
import org.springbootFlightBooking.Entity.PaymentMode;
import org.springbootFlightBooking.Entity.PaymentStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class PaymentDao {


    @Autowired
    private PaymentRepository paymentRepository;


    public Payment recordPayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

 
    public Optional<Payment> getPaymentById(Integer id) {
        return paymentRepository.findById(id);
    }

   
    public List<Payment> getPaymentByStatus(PaymentStatus status) {
        return paymentRepository.findByStatus(status);
    }
    
    public List<Payment> getPaymentByModeOfTransaction(PaymentMode mode){
    	return paymentRepository.findByMode(mode);
    }
    
    public List<Payment> getPaymentByBooking(Integer bookingId) {
        return paymentRepository.getPaymentByBookingId(bookingId);
    }


    public Payment updatePaymentStatus(Integer paymentId, PaymentStatus status) {

        int updated = paymentRepository.updatePaymentStatus(paymentId, status);

        if (updated == 0) {
            return null;
        }

        return paymentRepository.findById(paymentId).get();
    }

    public List<Payment> getPaymentByAmountGreaterThan(Double amount) {
        return paymentRepository.findByAmountGreaterThan(amount);
    }
    
    public Page<Payment> getPaymentByPaginationAndSorting(Pageable pageable) {
        return paymentRepository.findAll(pageable);
    }


    
    public boolean isEmpty() {
        return paymentRepository.count() == 0;
    }
    

    
}
