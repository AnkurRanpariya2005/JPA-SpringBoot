package com.hms.controller;

import com.hms.dto.OrderPlaceDto;
import com.hms.entity.Order;
import com.hms.entity.User;
import com.hms.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final UserRepository userRepository;

    public OrderController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @PostMapping("/place")
    public ResponseEntity<User> placeOrder(@RequestParam("userId") Long userId, @RequestBody OrderPlaceDto orderPlaceDto){

        Optional<User> user = userRepository.findById(userId);

        if(!user.isPresent()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PLACED");
        order.setAmount(orderPlaceDto.getAmount());
        order.setUser(user.get());

        user.get().getOrders().add(order);

        userRepository.save(user.get());

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(user.get());

    }
}
