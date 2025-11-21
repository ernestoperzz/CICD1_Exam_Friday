package atu.ie.cicd1_exam_friday.VehicleBookingController;

import atu.ie.cicd1_exam_friday.VehicleBooking.VehicleBooking;
import atu.ie.cicd1_exam_friday.VehicleBookingService.VehicleBookingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/VehicleBooking")
public class VehicleBookingController {

    private final VehicleBookingService service;

    public VehicleBookingController(VehicleBookingService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<VehicleBooking>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/id")
    public ResponseEntity<VehicleBooking>getOne(@PathVariable String id) {
        Optional<VehicleBooking> maybe = service.findById(id);
        if(maybe.isPresent()){
            return ResponseEntity.ok(maybe.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<VehicleBooking> create(@Valid @RequestBody VehicleBooking vehicleBooking) {
        VehicleBooking created = service.create(vehicleBooking);
        return ResponseEntity
                .created(URI.create("/api/VehicleBooking/id"))
                .body(created);
    }
    @PutMapping
    public ResponseEntity<VehicleBooking> update(@Valid @RequestBody VehicleBooking vehicleBooking) {
        return null;
    }

    @DeleteMapping
    public ResponseEntity<VehicleBooking> delete(@Valid @RequestBody VehicleBooking vehicleBooking) {
        return null;
    }
}
