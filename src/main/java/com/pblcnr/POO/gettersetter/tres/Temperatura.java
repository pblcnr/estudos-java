package com.pblcnr.POO.gettersetter.tres;

public class Temperatura {
    private double celsius;

    public double getFahrenheit() {
        return celsius * 9 / 5 + 32;
    }

    public void setFahrenheit(double f) {
        this.celsius = (f - 32) * 5 / 9;
    }

    public double getKelvin() {
        return celsius + 273.15;
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        this.celsius = celsius;
    }
}
