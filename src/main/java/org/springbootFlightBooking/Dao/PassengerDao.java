package org.springbootFlightBooking.Dao;

import java.util.List;
import java.util.Optional;

import org.springbootFlightBooking.Entity.Flight;
import org.springbootFlightBooking.Entity.Passenger;
import org.springbootFlightBooking.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;




	@Repository
	public class PassengerDao{
		
		@Autowired
		private PassengerRepository passengerRepository;
		
		
		
		public Passenger addPassenger(Passenger passenger) {
			
			return passengerRepository.save(passenger);
			
		}
		
		
		public List<Passenger> getAllpassenger(){
			
			return passengerRepository.findAll();
		}
		
		public Optional<Passenger> getPassengerById(Integer id) {
			
			return passengerRepository.findById(id);
			
		}
		
		public Passenger getPassengerByContactNumber(long contactNumber) {
			
			return passengerRepository.findByContactNumber(contactNumber);
		}
		
		public Passenger updatePassengerInfo(Passenger passenger) {
		    return passengerRepository.save(passenger);
		}
		
		public List<Passenger> getPassengerByFlight(Integer flightId){
			return passengerRepository.findByFlightId(flightId);
		}
		public boolean existsById(Integer id) {
	        return passengerRepository.existsById(id);
	    }
		public Page<Passenger> getPassengerByPaginationAndSorting(Pageable pageable) {
	        return passengerRepository.findAll(pageable);
	    }

		
		public boolean isEmpty() {
	        return passengerRepository.count() == 0;
	    }
	    
	
}



