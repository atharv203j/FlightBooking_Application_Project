package org.springbootFlightBooking.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springbootFlightBooking.Dao.BookingDao;
import org.springbootFlightBooking.Entity.Booking;
import org.springbootFlightBooking.Entity.BookingStatus;
import org.springbootFlightBooking.Entity.Flight;
import org.springbootFlightBooking.Entity.Passenger;
import org.springbootFlightBooking.Entity.Payment;
import org.springbootFlightBooking.dto.FlightResponseStructure;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private BookingDao bookingDao;

    // Create Booking
    public ResponseEntity<FlightResponseStructure<Booking>> createBooking(Booking booking) {
        FlightResponseStructure<Booking> response = new FlightResponseStructure<>();
        Booking savedBooking = bookingDao.createBooking(booking);
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setName("Booking created successfully");
        response.setData(savedBooking);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get all bookings
    public ResponseEntity<FlightResponseStructure<List<Booking>>> getAllBookings() {
        FlightResponseStructure<List<Booking>> response = new FlightResponseStructure<>();
        List<Booking> bookings = bookingDao.getAllBookings();
        if (bookings.isEmpty()) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setName("No bookings found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        response.setStatusCode(HttpStatus.OK.value());
        response.setName("Bookings retrieved successfully");
        response.setData(bookings);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get booking by ID
    public ResponseEntity<FlightResponseStructure<Booking>> getBookingById(Integer id) {
        FlightResponseStructure<Booking> response = new FlightResponseStructure<>();
        Optional<Booking> opt = bookingDao.getBookingById(id);
        if (opt.isPresent()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setName("Booking found");
            response.setData(opt.get());
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        response.setStatusCode(HttpStatus.NOT_FOUND.value());
        response.setName("Booking not found");
        response.setData(null);
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // Get bookings by flight
    public ResponseEntity<FlightResponseStructure<List<Booking>>> getBookingByFlight(Flight flight) {
        FlightResponseStructure<List<Booking>> response = new FlightResponseStructure<>();
        List<Booking> bookings = bookingDao.getBookingsByFlight(flight);
        if (bookings.isEmpty()) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setName("No bookings found for this flight");
            response.setData(null);
        } else {
            response.setStatusCode(HttpStatus.OK.value());
            response.setName("Bookings retrieved successfully");
            response.setData(bookings);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get bookings by date
    public ResponseEntity<FlightResponseStructure<List<Booking>>> getBookingByDate(LocalDateTime arrivalTime) {
        FlightResponseStructure<List<Booking>> response = new FlightResponseStructure<>();
        List<Booking> bookings = bookingDao.getBookingsByDate(arrivalTime);
        if (bookings.isEmpty()) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setName("No bookings found for this date");
            response.setData(null);
        } else {
            response.setStatusCode(HttpStatus.OK.value());
            response.setName("Bookings retrieved successfully");
            response.setData(bookings);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get bookings by status
    public ResponseEntity<FlightResponseStructure<List<Booking>>> getBookingByStatus(String status) {
        FlightResponseStructure<List<Booking>> response = new FlightResponseStructure<>();
        List<Booking> bookings = bookingDao.getBookingsByStatus(status);
        if (bookings.isEmpty()) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setName("No bookings found for this status");
            response.setData(null);
        } else {
            response.setStatusCode(HttpStatus.OK.value());
            response.setName("Bookings retrieved successfully");
            response.setData(bookings);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get all passengers from a booking
    public ResponseEntity<FlightResponseStructure<List<Passenger>>> getAllPassengersFromBooking(Integer bookingId) {
        FlightResponseStructure<List<Passenger>> response = new FlightResponseStructure<>();
        List<Passenger> passengers = bookingDao.getAllPassengersFromBooking(bookingId);
        if (passengers.isEmpty()) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setName("No passengers found for this booking");
            response.setData(null);
        } else {
            response.setStatusCode(HttpStatus.OK.value());
            response.setName("Passengers retrieved successfully");
            response.setData(passengers);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get payment details from a booking
    public ResponseEntity<FlightResponseStructure<List<Payment>>> getpaymentDetailsFromBooking(Integer bookingId) {
        FlightResponseStructure<List<Payment>> response = new FlightResponseStructure<>();
        List<Payment> payments = bookingDao.getPaymentDetailsOfBooking(bookingId);
        if (payments.isEmpty()) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setName("No payments found for this booking");
            response.setData(null);
        } else {
            response.setStatusCode(HttpStatus.OK.value());
            response.setName("Payments retrieved successfully");
            response.setData(payments);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Update booking status
    public ResponseEntity<FlightResponseStructure<String>> updateBookingStatus(Integer bookingId, String status) {
        FlightResponseStructure<String> response = new FlightResponseStructure<>();
        BookingStatus bookingStatus;
        try {
            bookingStatus = BookingStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            response.setStatusCode(HttpStatus.BAD_REQUEST.value());
            response.setName("Invalid booking status. Allowed: PENDING, CONFIRMED, CANCELLED");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        boolean updated = bookingDao.updateBookingStatus(bookingId, bookingStatus);
        if (updated) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setName("Booking status updated successfully");
            response.setData("Booking " + bookingId + " is now " + bookingStatus);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setName("Booking not found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // Delete booking
    public ResponseEntity<FlightResponseStructure<String>> deleteBooking(Integer id) {
        FlightResponseStructure<String> response = new FlightResponseStructure<>();
        boolean deleted = bookingDao.deleteBooking(id);
        if (deleted) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setName("Booking deleted successfully");
            response.setData("Booking " + id + " removed");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setName("Booking not found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // Pagination

    public ResponseEntity<FlightResponseStructure<Page<Booking>>> getBookingByPagination(
            int pageNumber, int pageSize, String field) {

        FlightResponseStructure<Page<Booking>> response = new FlightResponseStructure<>();

        Page<Booking> page = bookingDao.getBookingByPaginationAndSorting(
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
