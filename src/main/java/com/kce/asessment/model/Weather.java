package com.kce.asessment.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "weather")
public class Weather {

   @Id
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "WEATHER_SEQ")
@SequenceGenerator(
    name = "WEATHER_SEQ",
    sequenceName = "WEATHER_SEQ",
    allocationSize = 1
)
    private Long id;

    private LocalDate date;
    private Double temperature;
    private Double humidity;
    private Double pressure;
    private String condition;

    public Weather() {}

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getHumidity() {
        return humidity;
    }

    public void setHumidity(Double humidity) {
        this.humidity = humidity;
    }

    public Double getPressure() {
        return pressure;
    }

    public void setPressure(Double pressure) {
        this.pressure = pressure;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }
}