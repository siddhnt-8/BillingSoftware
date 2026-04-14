package com.example.billingsoftware.controller;

import com.example.billingsoftware.io.OrderResponse;
import com.example.billingsoftware.io.PaymentRequest;
import com.example.billingsoftware.io.PaymentVerificationRequest;
import com.example.billingsoftware.io.RazorpayOrderResponse;
import com.example.billingsoftware.service.OrderService;
import com.example.billingsoftware.service.RazorpayService;
import com.razorpay.RazorpayException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final RazorpayService razorpayService;
    private final OrderService orderService;

    @PostMapping("/create-order")
    @ResponseStatus(HttpStatus.CREATED)
    public RazorpayOrderResponse createRazorpayOrder(@RequestBody PaymentRequest request) throws RazorpayException{
        return razorpayService.createOrder(request.getAmount(), request.getCurrency());
    }

    @PostMapping("/verify")
    public OrderResponse verifyResponse(@RequestBody PaymentVerificationRequest request){
        return orderService.verifyPayment(request);
    }

}
