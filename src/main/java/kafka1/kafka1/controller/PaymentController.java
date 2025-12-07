package kafka1.kafka1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import kafka1.kafka1.model.PaymentEvent;
import kafka1.kafka1.producer.PaymentEventProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class PaymentController {
    @Autowired
    private PaymentEventProducer paymentEventProducer;
    
    @PostMapping("/payments")
    public ResponseEntity<String> createPayment(@RequestBody PaymentEvent paymentEvent) {
        paymentEventProducer.sendPaymentEvent(paymentEvent);
        return ResponseEntity.ok("Payment event sent to Kafka");
    }
    
}
