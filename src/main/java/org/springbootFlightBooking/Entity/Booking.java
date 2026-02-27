package org.springbootFlightBooking.Entity;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "DATETIME")
    private LocalDateTime bookingDate;

    @Column(columnDefinition = "DATETIME")
    private LocalDateTime arrivedDateTime;

    private Integer totalSeats;
    private Double price;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    @ManyToOne
    @JoinColumn(name = "flight_id")
    private Flight flight;
    
    @OneToMany(mappedBy="booking",cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Passenger> passenger;
    
    
    @OneToOne(mappedBy ="booking" ,cascade = CascadeType.ALL)
    @JsonManagedReference
    private Payment payment;
    
    
    public List<Passenger> getPassenger() {
		return passenger;
	}
	public void setPassenger(List<Passenger> passenger) {
		this.passenger = passenger;
	}
	public Payment getPayment() {
		return payment;
	}
	public void setPayment(Payment payment) {
		this.payment = payment;
	}
	// Getters & Setters
    public Integer getId() {
    	return id; 
    	}
    public void setId(Integer id) {
    	this.id = id; 
    	}

    public LocalDateTime getBookingDate() {
    	return bookingDate; 
    	}
    public void setBookingDate(LocalDateTime bookingDate) {
    	this.bookingDate = bookingDate; 
    	}

    public LocalDateTime getArrivedDateTime() {
    	return arrivedDateTime;
    	}
    public void setArrivedDateTime(LocalDateTime arrivedDateTime) { 
    	this.arrivedDateTime = arrivedDateTime; 
    	}

    public Integer getTotalSeats() { 
    	return totalSeats; 
    	}
    public void setTotalSeats(Integer totalSeats) { 
    	this.totalSeats = totalSeats; 
    	}

    public Double getPrice() { return price; 
    }
    public void setPrice(Double price) {
    	this.price = price; 
    	}

    public BookingStatus getStatus() { 
    	return status; 
    	}
    public void setStatus(BookingStatus status) { 
    	this.status = status; 
    	}

    public Flight getFlight() {
    	return flight; 
    	}
    public void setFlight(Flight flight) {
    	this.flight = flight; 
    	}
}
