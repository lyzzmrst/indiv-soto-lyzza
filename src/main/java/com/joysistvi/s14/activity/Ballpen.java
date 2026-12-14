package com.joysistvi.s14.activity;

public class Ballpen extends Pen {
    private double pointSize;

    public Ballpen(String brand, String color, double weightInGrams, double pointSize) {
        super(brand, color, weightInGrams);
        this.pointSize = pointSize;
    }

    @Override
    public void write(){
        System.out.println("Writing smoothly with a ballpen.");
    }

    @Override
    public String toString() {
        return "=== Ballpen ===\n" +
                "Type: Ballpen\n" +
                super.toString() + "\n" +
                "Point Size: " + pointSize;

    }

    public double getPointSize() {
        return pointSize;
    }

    public void setPointSize(double pointSize) {
        this.pointSize = pointSize;
    }
}
