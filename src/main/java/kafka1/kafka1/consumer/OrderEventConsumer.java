package kafka1.kafka1.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import kafka1.kafka1.model.OrderEvent;

@Service
public class OrderEventConsumer {
    @KafkaListener(topics = "order-events", groupId = "order-group")
    public void consumeOrderEvent(OrderEvent orderEvent) {
        System.out.println("Received Order Event: orderId=" + orderEvent.getOrderId());
    }
}
