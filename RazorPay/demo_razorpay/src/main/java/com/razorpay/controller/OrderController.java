package com.razorpay.controller;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.payload.OrderDetail;
import org.json.JSONObject;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    //http://localhost:9099/api/orders/createOrder
    @PostMapping("/createOrder")
    public String createOrder(@RequestBody OrderDetail orderDetail) throws RazorpayException {
        RazorpayClient razorpay = new RazorpayClient("rzp_test_ncCyvN9ps8wrNZ", "pOHJ7uIy8TMWkHHkCrVFtQKV");

        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount",orderDetail.getAmount());
        orderRequest.put("currency",orderDetail.getCurrency());
        orderRequest.put("receipt", UUID.randomUUID().toString());
        JSONObject notes = new JSONObject();
        notes.put(orderDetail.getNoteSubject(), orderDetail.getNoteContent());
        orderRequest.put("notes",notes);

        Order order = razorpay.orders.create(orderRequest);
        return order.get("id").toString();
    }
}
