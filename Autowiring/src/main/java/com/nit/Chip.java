package com.nit;


public class Chip {

    String producer;
    String power;

    public void setProducer(String producer) {
        this.producer = producer;
    }

    public void setPower(String power) {
        this.power = power;
    }

    @Override
    public String toString() {
        return "Chip [producer=" + producer + ", power=" + power + "]";
    }
}