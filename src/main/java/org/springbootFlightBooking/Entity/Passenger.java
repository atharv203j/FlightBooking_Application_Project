package org.springbootFlightBooking.Entity;
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Passenger {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String name;
	private Integer age;
	private String gender;
	private long contactNumber;
	private long seatNumber;
	
	@ManyToOne
	@JoinColumn(name = "bookingId")
	@JsonBackReference
	private Booking booking;
	
	@ManyToOne
	@JoinColumn(name="flightId")
	private Flight flight;

	// Getters & Setters
	public Integer getId() { 
		return id; 
		}
	public void setId(Integer id) { 
		this.id = id; 
		}
	public String getName() { 
		return name; 
		}
	public void setName(String name) { 
		this.name = name; 
		}
	public Integer getAge() {
		return age; 
		}
	public void setAge(Integer age) {
		this.age = age; 
		}
	public String getGender() {
		return gender; 
		}
	public void setGender(String gender) {
		this.gender = gender; 
		}
	public long getContactNumber() { 
		return contactNumber; 
		}
	public void setContactNumber(long contactNumber) {
		this.contactNumber = contactNumber; 
		}
	public long getSeatNumber() {
		return seatNumber; 
		}
	public void setSeatNumber(long seatNumber) { 
		this.seatNumber = seatNumber; 
		}
	public Booking getBooking() {
		return booking; 
		}
	public void setBooking(Booking booking) {
		this.booking = booking;
		}
	public Flight getFlight() { 
		return flight; 
		}
	public void setFlight(Flight flight) { 
		this.flight = flight; 
		}
}
