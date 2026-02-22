package com.Opps.Programs;

public class Cars {

    private String carBrand;
    private String colur;
    private int modelYear;
    private double price;
    private int speed;

    public String getCarBrand() {
        return carBrand;
    }

    public void setCarBrand(String carBrand) {
        this.carBrand = carBrand;
    }

    public String getColur() {
        return colur;
    }

    public void setColur(String colur) {
        this.colur = colur;
    }

    public int getModelYear() {
        return modelYear;
    }

    public void setModelYear(int modelYear) {
        this.modelYear = modelYear;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void accelerate(int increment){
        speed += increment;

    }
    public void brake(int decrement){
        speed -= decrement;
        if(speed < 0){
            speed = 0;
        }

    }
}
