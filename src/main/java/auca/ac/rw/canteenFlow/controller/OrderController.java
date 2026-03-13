package auca.ac.rw.canteenFlow.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import auca.ac.rw.canteenFlow.model.ItemStatus;
import auca.ac.rw.canteenFlow.model.MenuItem;
import auca.ac.rw.canteenFlow.model.Order;
import auca.ac.rw.canteenFlow.model.OrderStatus;
import auca.ac.rw.canteenFlow.service.OrderService;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/menu/add")
    public ResponseEntity<MenuItem> addMenuItem(@Valid @RequestBody MenuItem menuItem) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.saveMenuItem(menuItem));
    }

    @PostMapping("/order/place/{userId}")
    public ResponseEntity<String> placeOrder(@PathVariable Long userId, @RequestBody List<Long> menuItemIds) {
        String result = orderService.placeOrder(userId, menuItemIds);
        if (result.startsWith("Error:")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping("/menu/all")
    public ResponseEntity<Page<MenuItem>> getAllMenuItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {

        Page<MenuItem> menuPage = orderService.getAllMenuItems(page, size, sortBy);
        return ResponseEntity.ok(menuPage);
    }

    @GetMapping("/order/all")
    public ResponseEntity<Page<Order>> getAllOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "orderDate") String sortBy) {

        Page<Order> orderPage = orderService.getAllOrders(page, size, sortBy);
        return ResponseEntity.ok(orderPage);
    }

    @GetMapping("/menu/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(@PathVariable Long id) {
        return orderService.getMenuItemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));
    }

    @GetMapping("/order/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));
    }

    @GetMapping("/order/user/{userId}")
    public ResponseEntity<List<Order>> getOrdersByUserId(@PathVariable Long userId) {
        List<Order> orders = orderService.getOrdersByUserId(userId);
        if (orders.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(orders);
    }

    @PatchMapping("/order/status/{id}")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        Order updated = orderService.updateOrderStatus(id, status);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @PutMapping("/menu/update/{id}")
    public ResponseEntity<MenuItem> updateMenuItem(@PathVariable Long id, @Valid @RequestBody MenuItem menuItem) {
        MenuItem updatedItem = orderService.updateMenuItem(id, menuItem);
        if (updatedItem == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(updatedItem);
    }

    @PatchMapping("/menu/status/{id}")
    public ResponseEntity<MenuItem> changeStatus(@PathVariable Long id, @RequestParam ItemStatus status) {
        MenuItem updated = orderService.updateItemStatus(id, status);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/menu/delete/{id}")
    public ResponseEntity<String> deleteItem(@PathVariable Long id) {
        String result = orderService.deleteMenuItem(id);
        if (result.startsWith("Error")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }
        return ResponseEntity.ok(result);
    }
}
