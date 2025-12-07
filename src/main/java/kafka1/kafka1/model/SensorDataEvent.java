package kafka1.kafka1.model;

public class SensorDataEvent {
    private String sensorId;
    private double value;

    public SensorDataEvent() {
    }

    public SensorDataEvent(String sensorId, double value) {
        this.sensorId = sensorId;
        this.value = value;
    }

    public String getSensorId() {
        return sensorId;
    }
    public void setSensorId(String sensorId) {
        this.sensorId = sensorId;
    }

    public double getValue() {
        return value;
    }
    public void setValue(double value) {
        this.value = value;
    }
}
