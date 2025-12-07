package kafka1.kafka1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import kafka1.kafka1.model.SensorDataEvent;
import kafka1.kafka1.producer.SensorDataEventProducer;

@RestController
public class SensorDataController {
    @Autowired
    private SensorDataEventProducer sensorDataEventProducer;

    @PostMapping("/sensor-data/{sensorId}/data")
    public ResponseEntity<String> sendSensorData(@PathVariable String sensorId, @RequestBody double value) {
        SensorDataEvent sensorDataEvent = new SensorDataEvent(sensorId, value);
        sensorDataEventProducer.sendSensorDataEvent(sensorDataEvent);
        return ResponseEntity.ok("Sensor data event sent to Kafka");
    }
}
