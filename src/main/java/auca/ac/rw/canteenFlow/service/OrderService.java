package auca.ac.rw.canteenFlow.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.canteenFlow.model.ItemStatus;
import auca.ac.rw.canteenFlow.model.MenuItem;
import auca.ac.rw.canteenFlow.model.Order;
import auca.ac.rw.canteenFlow.model.OrderStatus;
import auca.ac.rw.canteenFlow.model.User;
import auca.ac.rw.canteenFlow.model.Wallet;
import auca.ac.rw.canteenFlow.repository.MenuRepository;
import auca.ac.rw.canteenFlow.repository.OrderRepository;
import auca.ac.rw.canteenFlow.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private MenuRepository menuRepository;

    @Autowired
    private UserRepository userRepository;

    public MenuItem saveMenuItem(MenuItem menuItem) {
        return menuRepository.save(menuItem);
    }

    public String placeOrder(Long userId, List<Long> menuItemIds) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            return "Error: User not found.";
        }
        User user = userOpt.get();

        List<MenuItem> selectedItems = menuRepository.findAllById(menuItemIds);
        if (selectedItems.isEmpty()) {
            return "Error: No valid menu items selected.";
        }

        double total = 0.0;
        for (MenuItem item : selectedItems) {
            total += item.getPrice();
        }
        Wallet userWallet = user.getWallet();
        if (userWallet.getBalance() < total) {
            return "Error: Insufficient funds ! Your balance is " + userWallet.getBalance()
                    + " RWF, but the total order amount is " + total + " RWF.";
        }
        userWallet.setBalance(userWallet.getBalance() - total);

        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        order.setTotalAmount(total);
        order.setUser(user);
        order.setMenuItems(selectedItems);
        orderRepository.save(order);

        return "Success! Order placed with total amount: " + total + " RWF.";
    }

    public Page<MenuItem> getAllMenuItems(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return menuRepository.findAll(pageable);
    }

    public Page<Order> getAllOrders(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return orderRepository.findAll(pageable);
    }

    public MenuItem updateMenuItem(Long id, MenuItem newMenuData) {
        Optional<MenuItem> existingItemOpt = menuRepository.findById(id);

        if (existingItemOpt.isPresent()) {
            MenuItem existingItem = existingItemOpt.get();
            existingItem.setName(newMenuData.getName());
            existingItem.setPrice(newMenuData.getPrice());
            existingItem.setStatus(newMenuData.getStatus());
            existingItem.setEstimatedPrepTime(newMenuData.getEstimatedPrepTime());

            return menuRepository.save(existingItem);
        }
        return null;
    }

    public String deleteMenuItem(Long id) {
        if (!menuRepository.existsById(id)) {
            return "Error: Item not found.";
        }
        menuRepository.deleteById(id);
        return "Success: Item deleted.";
    }

    public Optional<MenuItem> getMenuItemById(Long id) {
        return menuRepository.findById(id);
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public Order updateOrderStatus(Long id, OrderStatus status) {
        Optional<Order> orderOpt = orderRepository.findById(id);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            order.setStatus(status);
            return orderRepository.save(order);
        }
        return null;
    }

    public MenuItem updateItemStatus(Long id, ItemStatus status) {
        Optional<MenuItem> itemOpt = menuRepository.findById(id);
        if (itemOpt.isPresent()) {
            MenuItem item = itemOpt.get();
            item.setStatus(status);
            return menuRepository.save(item);
        }
        return null;
    }
}
