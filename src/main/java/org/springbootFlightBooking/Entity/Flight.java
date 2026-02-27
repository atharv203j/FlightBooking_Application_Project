package org.springbootFlightBooking.Entity;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
public class Flight {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String airline;
    private String source;
    private String destination;

    @Column(columnDefinition = "DATETIME")
    private LocalDateTime arrivalTime;

    @Column(columnDefinition = "DATETIME")
    private LocalDateTime departureDateTime;

    private Integer totalSeats;
    private Double price;

    @JsonIgnore
    @OneToMany(mappedBy = "flight")
    private List<Booking> bookings;
    
    @OneToMany(mappedBy="flight")
    @JsonIgnore
    private List<Passenger> passenger;

    // Getters & Setters
    public Integer getId() { 
    	return id; 
    	}
    public void setId(Integer id) {
    	this.id = id; 
    	}

    public String getAirline() {
    	return airline; 
    	}
    public void setAirline(String airline) {
    	this.airline = airline; 
    	}

    public String getSource() {
    	return source; 
    	}
    public void setSource(String source) {
    	this.source = source; 
    	}

    public String getDestination() {
    	return destination; 
    	}
    public void setDestination(String destination) {
    	this.destination = destination; 
    	}

    public LocalDateTime getArrivalTime() {
    	return arrivalTime; 
    	}
    public void setArrivalTime(LocalDateTime arrivalTime) {
    	this.arrivalTime = arrivalTime; 
    	}

    public LocalDateTime getDepartureDateTime() {
    	return departureDateTime; 
    	}
    public void setDepartureDateTime(LocalDateTime departureDateTime) {
    	this.departureDateTime = departureDateTime; 
    	}

    public List<Passenger> getPassenger() {
		return passenger;
	}
	public void setPassenger(List<Passenger> passenger) {
		this.passenger = passenger;
	}
	public Integer getTotalSeats() { return totalSeats; }
    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
}
