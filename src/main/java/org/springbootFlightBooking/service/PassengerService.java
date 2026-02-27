package org.springbootFlightBooking.service;

import java.util.List;
import java.util.Optional;

import org.springbootFlightBooking.Dao.PassengerDao;
import org.springbootFlightBooking.Entity.Flight;
import org.springbootFlightBooking.Entity.Passenger;
import org.springbootFlightBooking.dto.FlightResponseStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class PassengerService {
	
	@Autowired
	private PassengerDao passengerDao;
	
	
	
	public ResponseEntity<FlightResponseStructure<Passenger>> addPassenger(Passenger passenger){
		
		FlightResponseStructure<Passenger> response=new FlightResponseStructure<>();
		
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setData(passengerDao.addPassenger(passenger));
		response.setName("The Passenger is added...");
		
		return new ResponseEntity<>(response,HttpStatus.CREATED);
		
			
	}
	
	public ResponseEntity<FlightResponseStructure<List<Passenger>>> getAllPassenger(){
		
		FlightResponseStructure<List<Passenger>> response=new FlightResponseStructure<>();
		
		if(passengerDao.isEmpty()) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setData(null);
			response.setName("The Passengers are not avaliable..");
		}
		
		else {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setData(passengerDao.getAllpassenger());
			response.setName("The Passengers are Avaliable...");
		}
		
		return new ResponseEntity<>(response,HttpStatus.FOUND);
	}
	
	public ResponseEntity<FlightResponseStructure<Passenger>> getPassengerById(Integer id){
		
		FlightResponseStructure<Passenger> response=new FlightResponseStructure<>();
		Optional<Passenger> opt=passengerDao.getPassengerById(id);
		
		if(opt.isEmpty()) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setData(null);
			response.setName("The id is not found...");
		}
		
		response.setStatusCode(HttpStatus.FOUND.value());
		response.setData(opt.get());
		response.setName("The data is Found...");
		
		return new ResponseEntity<>(response,HttpStatus.FOUND);
		
	}
	
	public ResponseEntity<FlightResponseStructure<Passenger>> getPassengerByContactNumber(long contactNumber){
		
		FlightResponseStructure<Passenger> response=new FlightResponseStructure<>();
		
		if(passengerDao.isEmpty()) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setData(null);
			response.setName("The data Not avaliable");
		}
		response.setStatusCode(HttpStatus.FOUND.value());
		response.setData(passengerDao.getPassengerByContactNumber(contactNumber));
		response.setName("The data Not avaliable");
		return new ResponseEntity<>(response,HttpStatus.FOUND);
		
	}
	
	public ResponseEntity<FlightResponseStructure<Passenger>> updatePassengerInfo(Passenger passenger) {

        FlightResponseStructure<Passenger> response = new FlightResponseStructure<>();

        // Check if passenger exists
        if (passenger.getId() == null || !passengerDao.existsById(passenger.getId())) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setData(null);
            response.setName("Passenger not found with ID: " + passenger.getId());
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        Passenger updatedPassenger = passengerDao.updatePassengerInfo(passenger);

        response.setStatusCode(HttpStatus.OK.value());
        response.setData(updatedPassenger);
        response.setName("Passenger details updated successfully.");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
	
	public ResponseEntity<FlightResponseStructure<List<Passenger>>> getPassengerByFlight(Integer flightId){
		FlightResponseStructure<List<Passenger>> response=new FlightResponseStructure();
		
		if(passengerDao.isEmpty()) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setData(null);
			response.setName("The data not found...");
		}
		
		response.setStatusCode(HttpStatus.FOUND.value());
		response.setData(passengerDao.getPassengerByFlight(flightId));
		response.setName("The Flight Data Found successfully...");
		
		return new ResponseEntity<>(response,HttpStatus.FOUND);
	}
	
	

    public ResponseEntity<FlightResponseStructure<Page<Passenger>>> getPassengerByPagination(
            int pageNumber, int pageSize, String field) {

        FlightResponseStructure<Page<Passenger>> response = new FlightResponseStructure<>();

        Page<Passenger> page = passengerDao. getPassengerByPaginationAndSorting(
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
