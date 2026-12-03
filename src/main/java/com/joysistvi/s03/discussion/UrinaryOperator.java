package com.joysistvi.s03.discussion;

public class UrinaryOperator {

    public static void main(String[] args) {
        // negating an expression (-)
        int x = 10;
        System.out.println(-x);

        // inverting a value of a boolean, "!" logical not
        boolean isActive = true;
        System.out.println(!isActive);

        // incrementing/decrementing  a value by one (++)/(--)
        // pre / post
        int num = 15;
        System.out.println(++num);
        System.out.println(--num);

        System.out.println(num++); // pre increment
        System.out.println(num); // post increment

        System.out.println(num--); // pre increment
        System.out.println(num); // post increment
    }
}
