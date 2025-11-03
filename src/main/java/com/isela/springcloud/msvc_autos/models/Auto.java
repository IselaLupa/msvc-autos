package com.isela.springcloud.msvc_autos.models;

public class Auto {
    private Long id;
    private String licensePlate;
    private String brand;
    private String model;
    private String engineSeries;
    private Integer numberOfSeats;

    public Auto(Long id, String licensePlate, String brand, String model, String engineSeries, Integer numberOfSeats) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.brand = brand;
        this.model = model;
        this.engineSeries = engineSeries;
        this.numberOfSeats = numberOfSeats;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getEngineSeries() { return engineSeries; }
    public void setEngineSeries(String engineSeries) { this.engineSeries = engineSeries; }
    public Integer getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(Integer numberOfSeats) { this.numberOfSeats = numberOfSeats; }
}
