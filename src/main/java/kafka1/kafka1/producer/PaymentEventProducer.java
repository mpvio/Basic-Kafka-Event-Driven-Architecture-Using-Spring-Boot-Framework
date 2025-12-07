package kafka1.kafka1.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import kafka1.kafka1.model.PaymentEvent;

@Service
public class PaymentEventProducer {
    private static final String TOPIC = "payment-events";

    @Autowired
    private KafkaTemplate<String, PaymentEvent> kafkaTemplate;
    
    public void sendPaymentEvent(PaymentEvent paymentEvent) {
        kafkaTemplate.send(TOPIC, paymentEvent);
    }
}
