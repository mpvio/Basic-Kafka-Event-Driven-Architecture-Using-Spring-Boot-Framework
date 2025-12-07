package kafka1.kafka1.model;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class DataAggregator {
    private final Map<String, Double> sensorDataMap = new HashMap<>();

    public void aggregate(SensorDataEvent event) {
        double currentValue = sensorDataMap.getOrDefault(event.getSensorId(), 0.0);
        double aggregatedValue = currentValue + event.getValue();
        sensorDataMap.put(event.getSensorId(), aggregatedValue);

        if (aggregatedValue > 100.0) {
            generateAlert(event.getSensorId(), aggregatedValue);
        }
    }

    private void generateAlert(String sensorId, double value) {
        System.out.println("Alert: Sensor " + sensorId + " has exceeded the threshold with value " + value);
    }
}
