package auca.ac.rw.canteenFlow.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.canteenFlow.model.Location; // Changed from Province to Location
import auca.ac.rw.canteenFlow.model.User;
import auca.ac.rw.canteenFlow.model.Wallet;
import auca.ac.rw.canteenFlow.repository.LocationRepository; // Changed from ProvinceRepository
import auca.ac.rw.canteenFlow.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private LocationRepository locationRepository;

    public String registerUser(User user, UUID villageId) {
        if (userRepository.existsByStudentId(user.getStudentId())) {
            return "Error: Student ID already exists.";
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            return "Error: Email already exists.";
        }

        Optional<Location> villageOptional = locationRepository.findById(villageId);
        if (villageOptional.isEmpty()) {
            return "Error: Village not found.";
        }

        user.setLocation(villageOptional.get());

        Wallet newWallet = new Wallet();
        newWallet.setBalance(5000.0);
        newWallet.setUser(user);
        user.setWallet(newWallet);

        userRepository.save(user);

        return "User registered successfully.";
    }

    public List<User> getUsersByProvinceName(String provinceName) {
        return userRepository.findUsersByProvinceName(provinceName);
    }

    public List<User> getUsersByProvinceCode(String provinceCode) {
        return userRepository.findUsersByProvinceCode(provinceCode);
    }

    public User updateUser(Long id, User newUserData) {
        Optional<User> existingUserOpt = userRepository.findById(id);

        if (existingUserOpt.isPresent()) {
            User existingUser = existingUserOpt.get();
            existingUser.setNames(newUserData.getNames());
            existingUser.setEmail(newUserData.getEmail());

            return userRepository.save(existingUser);
        }
        return null;
    }

    public String deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            return "Error: User not found!";
        }
        userRepository.deleteById(id);
        return "Success: User completely removed from the database.";
    }

    public Page<User> getAllUsers(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return userRepository.findAll(pageable);
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public String depositMoney(Long userId, Double amount) {
        if (amount <= 0)
            return "Error: Deposit amount must be positive.";

        return userRepository.findById(userId).map(user -> {
            Wallet wallet = user.getWallet();
            wallet.setBalance(wallet.getBalance() + amount);
            userRepository.save(user);
            return "Success! New balance: " + wallet.getBalance() + " RWF";
        }).orElse("Error: User not found.");
    }
}