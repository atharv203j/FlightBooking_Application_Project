package org.springbootFlightBooking.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Double amount;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;  

    private String transactionId;
    @Enumerated(EnumType.STRING)
    private PaymentMode mode;  
    
    
    
    public PaymentMode getMode() {
		return mode;
	}
	public void setMode(PaymentMode mode) {
		this.mode = mode;
	}
	@OneToOne
    @JoinColumn(name = "booking_id")
    @JsonBackReference
    private Booking booking; 
    

     public Booking getBooking() {
		return booking;
	}
	public void setBooking(Booking booking) {
		this.booking = booking;
	}
	 public Integer getId() { 
    	 
       return id;
       
        	}
    public void setId(Integer id) { 
    	this.id = id; 
    	}

    public Double getAmount() { 
    	return amount; 
    	}
    public void setAmount(Double amount) {
    	this.amount = amount; 
    	}

    public PaymentStatus getStatus() {
    	return status; 
    	}
    public void setStatus(PaymentStatus status) {
    	this.status = status; 
    	}

    public String getTransactionId() { 
    	return transactionId; 
    	}
    public void setTransactionId(String transactionId) {
    	
    	this.transactionId = transactionId; 
    	
    	}
}
