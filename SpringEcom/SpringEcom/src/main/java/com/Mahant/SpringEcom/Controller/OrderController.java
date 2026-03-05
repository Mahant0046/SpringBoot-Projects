package com.Mahant.SpringEcom.Controller;

import com.Mahant.SpringEcom.Model.dto.OrderItemRequest;
import com.Mahant.SpringEcom.Model.dto.OrderRequest;
import com.Mahant.SpringEcom.Model.dto.OrderResponse;
import com.Mahant.SpringEcom.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/orders/place")
    public ResponseEntity<OrderResponse> placeOder(@RequestBody OrderRequest orderRequest){
        OrderResponse orderResponse=orderService.placeOrder(orderRequest);
        return new ResponseEntity<>(orderResponse, HttpStatus.CREATED);
    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>> getAllOrders(@RequestBody OrderRequest orderRequest){
        List<OrderResponse> responses=orderService.getAllOrderResponses(orderRequest);
        return new ResponseEntity<>(responses,HttpStatus.OK);
    }

}
