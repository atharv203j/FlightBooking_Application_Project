package org.springbootFlightBooking.Dao;

import org.springbootFlightBooking.Entity.Booking;
import org.springbootFlightBooking.Entity.BookingStatus;
import org.springbootFlightBooking.Entity.Flight;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springbootFlightBooking.Entity.Passenger;
import org.springbootFlightBooking.Entity.Payment;
import org.springbootFlightBooking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class BookingDao {

    @Autowired
    private BookingRepository bookingRepository;

    // Pagination
    
    public Page<Booking> getBookingByPaginationAndSorting(Pageable pageable) {
        return bookingRepository.findAll(pageable);
    }
        // Create Booking
    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Get booking by ID
    public Optional<Booking> getBookingById(Integer id) {
        return bookingRepository.findById(id);
    }

    // Get bookings by flight
    public List<Booking> getBookingsByFlight(Flight flight) {
        return bookingRepository.findByFlight(flight);
    }

    // Get bookings by date
    public List<Booking> getBookingsByDate(LocalDateTime arrivalTime) {
        return bookingRepository.findByArrivedDateTime(arrivalTime);
    }

    // Get bookings by status
    public List<Booking> getBookingsByStatus(String status) {
        try {
            BookingStatus bs = BookingStatus.valueOf(status.toUpperCase());
            return bookingRepository.findByStatus(bs);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid booking status: " + status);
        }
    }

    // Get all passengers from a booking
    public List<Passenger> getAllPassengersFromBooking(Integer bookingId) {
        return bookingRepository.getPassengersByBookingId(bookingId);
    }

    // Get payment details from a booking
    public List<Payment> getPaymentDetailsOfBooking(Integer bookingId) {
        return bookingRepository.getPaymentsByBookingId(bookingId);
    }

    // Update booking status
    public boolean updateBookingStatus(Integer bookingId, BookingStatus status) {
        Optional<Booking> opt = bookingRepository.findById(bookingId);
        if (opt.isEmpty()) return false;

        Booking booking = opt.get();
        booking.setStatus(status);
        bookingRepository.save(booking);
        return true;
    }

    // Delete booking
    public boolean deleteBooking(Integer id) {
        Optional<Booking> opt = bookingRepository.findById(id);
        if (opt.isPresent()) {
            bookingRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Check if empty
    public boolean isEmpty() {
        return bookingRepository.count() == 0;
    }
}
