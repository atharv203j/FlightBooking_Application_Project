package org.springbootFlightBooking.repository;
import java.util.List;

import org.springbootFlightBooking.Entity.Payment;
import org.springbootFlightBooking.Entity.PaymentMode;
import org.springbootFlightBooking.Entity.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {
	 Page<Payment> findAll(Pageable pageable);

    List<Payment> findByStatus(PaymentStatus status);




    @Query("SELECT p FROM Payment p WHERE p.booking.id = :bookingId")
    List<Payment> getPaymentByBookingId(Integer bookingId);


    @Modifying
    @Transactional
    @Query("UPDATE Payment p SET p.status = :status WHERE p.id = :paymentId")
    int updatePaymentStatus(@Param("paymentId") Integer paymentId,
                            @Param("status") PaymentStatus status);

    
    @Query("SELECT p FROM Payment p WHERE p.mode = :mode")
    List<Payment> findByMode(@Param("mode") PaymentMode mode);

    List<Payment> findByAmountGreaterThan(Double amount);
}
