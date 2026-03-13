package auca.ac.rw.canteenFlow.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.canteenFlow.model.Location;
import auca.ac.rw.canteenFlow.repository.LocationRepository;

@Service
public class LocationService {

    @Autowired
    private LocationRepository locationRepository;

    public Object saveChildLocation(Location location, String parentId) {
        if (parentId != null && !parentId.isEmpty()) {
            try {
                Optional<Location> parentOpt = locationRepository.findById(UUID.fromString(parentId));
                if (parentOpt.isPresent()) {
                    location.setParent(parentOpt.get());
                } else {
                    return "Parent location not found.";
                }
            } catch (IllegalArgumentException e) {
                return "Error: Invalid parent UUID format.";
            }
        }
        return locationRepository.save(location);
    }

    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public List<Location> getAllLocationsByProvince(String provinceName) {
        return locationRepository.findAll().stream()
                .filter(location -> provinceName.equalsIgnoreCase(resolveProvinceName(location)))
                .collect(Collectors.toList());
    }

    private String resolveProvinceName(Location location) {
        Location current = location;
        while (current != null && current.getParent() != null) {
            current = current.getParent();
        }
        return current != null ? current.getName() : "";
    }
}