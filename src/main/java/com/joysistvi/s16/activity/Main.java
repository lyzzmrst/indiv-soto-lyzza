package com.joysistvi.s16.activity;

public class Main {
    public static void main(String[] args) {

        // 'Pen' is abstract; cannot be instantiated
        Pen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0);
        Pen marker = new Marker("Pentel", "Red", 35.0, true);
        Pen pencil = new Pencil("Mongol", "Yellow", 10.0, "2B");


        System.out.println("=== testPen(): Ballpen ===");
        testPen(ballpen);
        System.out.println("\n=== testPen(): Marker ===");
        testPen(marker);
        System.out.println("\n=== testPen(): Pencil ===");
        testPen(pencil);


        System.out.println("\n=== testRefillable() ===");
        testRefillable((Refillable) ballpen);
        testRefillable((Refillable) marker);
        testRefillable((Refillable) pencil);

        System.out.println("\n=== testClickable() ===");
        testClickable((Clickable) ballpen);
        // Casting 'marker' to 'Clickable' will produce 'ClassCastException' for any non-null value
        // Casting 'pencil' to 'Clickable' will produce 'ClassCastException' for any non-null value


        Pen writingDemo = new Ballpen("Pilot", "Black", 20.0, 1.0);
        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");
    }

    public static void testPen(Pen pen) {
        System.out.println(pen);
        pen.write();
        pen.prepareToWrite();
        pen.store();
    }

    public static void testRefillable(Refillable refillable) {
        refillable.refill();
        System.out.println("Maximum refills: " + Refillable.MAX_REFILLS);
    }

    public static void testClickable(Clickable clickable) {
        clickable.click();
    }

}
