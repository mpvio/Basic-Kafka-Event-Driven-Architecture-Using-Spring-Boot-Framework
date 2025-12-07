package kafka1.kafka1.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import kafka1.kafka1.model.PaymentEvent;

@Service
public class PaymentEventConsumer {
    @KafkaListener(topics = "payment-events", groupId = "payment-group")
    public void consumePaymentEvent(PaymentEvent paymentEvent) {
        System.out.println("Received Payment Event: orderId=" + paymentEvent.getOrderId()
                + ", paymentId=" + paymentEvent.getPaymentId() + ", amount=" + paymentEvent.getAmount());
    }
}
