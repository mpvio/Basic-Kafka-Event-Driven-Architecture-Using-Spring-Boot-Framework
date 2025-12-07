package kafka1.kafka1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import kafka1.kafka1.model.OrderEvent;
import kafka1.kafka1.producer.OrderEventProducer;

@RestController
public class OrderController {
    @Autowired
    private OrderEventProducer orderEventProducer;

    @PostMapping("/orders")
    public ResponseEntity<String> createOrder(@RequestBody OrderEvent orderEvent) {
        orderEventProducer.sendOrderEvent(orderEvent);
        return ResponseEntity.ok("Order event sent to Kafka");
    }
}
