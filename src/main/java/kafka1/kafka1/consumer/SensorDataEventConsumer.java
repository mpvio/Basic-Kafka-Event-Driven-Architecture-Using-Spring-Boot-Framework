package kafka1.kafka1.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import kafka1.kafka1.model.DataAggregator;

@Service
public class SensorDataEventConsumer {

    @Autowired
    private DataAggregator dataAggregator;

    @Retryable(
        maxAttempts = 3, 
        backoff = @Backoff(delay = 2000)
    )

    @KafkaListener(topics = "sensor-data-events", groupId = "sensor-data-group")
    public void consumeSensorDataEvent(kafka1.kafka1.model.SensorDataEvent sensorDataEvent) {
        dataAggregator.aggregate(sensorDataEvent);
    }
}
