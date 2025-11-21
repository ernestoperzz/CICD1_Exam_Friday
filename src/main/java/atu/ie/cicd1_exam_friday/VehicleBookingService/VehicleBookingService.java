package atu.ie.cicd1_exam_friday.VehicleBookingService;

import atu.ie.cicd1_exam_friday.VehicleBooking.VehicleBooking;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class VehicleBookingService {
    private final List<VehicleBooking> store =new ArrayList<>();

    public List<VehicleBooking> findAll() {
        return new ArrayList<>(store);
    }

    public Optional<VehicleBooking> findById(String id) {
        for(VehicleBooking booking :  store){
            if(booking.getRegNumber().equals(id)){
                return Optional.of(booking);
            }
        }
        return Optional.empty();
    }
  public VehicleBooking create(VehicleBooking booking) {
        if(findById(booking.getRegNumber()).isPresent()){
            throw new IllegalArgumentException("Booking already exists");

        }
        store.add(booking);
        return booking;
  }

}
