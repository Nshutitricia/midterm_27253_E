package auca.ac.rw.canteenFlow.controller;

import java.util.List;

import auca.ac.rw.canteenFlow.model.Location;
import auca.ac.rw.canteenFlow.service.LocationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/location")
public class LocationController {

    @Autowired
    private LocationService locationService;

    @GetMapping("/all")
    public ResponseEntity<List<Location>> getAllLocations() {
        return ResponseEntity.ok(locationService.getAllLocations());
    }

    @GetMapping("/province/{provinceName}")
    public ResponseEntity<List<Location>> getAllLocationsByProvince(@PathVariable String provinceName) {
        return ResponseEntity.ok(locationService.getAllLocationsByProvince(provinceName));
    }

    @PostMapping(value = "/save", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveLocation(@Valid @RequestBody Location location,
            @RequestParam(required = false) String parentId) {

        Object response = locationService.saveChildLocation(location, parentId);

        if (response instanceof Location) {
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }
}