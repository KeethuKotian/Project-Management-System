package com.project1.projectmanagementsystem.controller;


import com.project1.projectmanagementsystem.Responce.PaymentLinkresponce;
import com.project1.projectmanagementsystem.modal.PlanType;
import com.project1.projectmanagementsystem.modal.User;
import com.project1.projectmanagementsystem.service.UserService;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Value("${razorpay.api.key}")
    private String apiKey;
    @Value("${razorpay.api.secret}")
    private String apiSecret;

    @Autowired
    private UserService userService;

    @PostMapping("/{planType}")
    public ResponseEntity<PaymentLinkresponce> createPaymentLink(@PathVariable PlanType planType,
                                                                 @RequestHeader("Authorization")String jwt)
                                                                 throws Exception{
   try {

       User user = userService.findUserprofileByJwt(jwt);
       int amount = 799 * 100;
       if (planType.equals(PlanType.ANNUALLY)) {
           amount = amount * 12;
           amount = (int) (amount * 0.7);
       }


       RazorpayClient razorpayClient = new RazorpayClient(apiKey, apiSecret);

       JSONObject paymentLinkRequest = new JSONObject();
       paymentLinkRequest.put("amount", amount);
       paymentLinkRequest.put("currency", "INR");

       JSONObject customer = new JSONObject();
       customer.put("name", user.getFullName());
       customer.put("email", user.getEmail());

       paymentLinkRequest.put("customer", customer);

       JSONObject notify = new JSONObject();
       notify.put("email", true);
       paymentLinkRequest.put("notify", notify);

       paymentLinkRequest.put("callback_url", "http://localhost:5173/upgrade_plan/success?planType=" + planType);

       PaymentLink payment = razorpayClient.paymentLink.create(paymentLinkRequest);

       String paymentLinkId = payment.get("id");
       String paymentLinkUrl = payment.get("short_url");

       PaymentLinkresponce res = new PaymentLinkresponce();
       res.setPayment_link_url(paymentLinkUrl);
       res.setPayment_link_id(paymentLinkId);

       return new ResponseEntity<>(res, HttpStatus.CREATED);
   } catch (Exception e) {
       throw new RuntimeException(e);
   }

    }


}
