package kafka1.kafka1.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import kafka1.kafka1.model.SensorDataEvent;

@Service
public class SensorDataEventProducer {
    private static final String TOPIC = "sensor-data-events";

    @Autowired
    private KafkaTemplate<String, SensorDataEvent> kafkaTemplate;
    public void sendSensorDataEvent(SensorDataEvent sensorDataEvent) {
        kafkaTemplate.send(TOPIC, sensorDataEvent);
    }
}
