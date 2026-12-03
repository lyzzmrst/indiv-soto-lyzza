package com.joysistvi.s02.activity;

public class DataType_Activity {
    public static void main(String[] args) {
        String typeOfCat = "Orange Cat or Ginger Cat";
        boolean isOrangeCatCute = true;
        byte genderImbalance = 80;
        long popularity = 370_000_000L;
        short energyLevel = 999;
        int historicalOrigins = 8000;
        float silliness = 85.000000F;
        double cuteness = 99.99999999999999999999;
        char markings = 'M';

        System.out.println("Type of Cat (String) : " + typeOfCat);
        System.out.println("Male-skewed (byte) : " + genderImbalance + "%");
        System.out.println("Signature forehead marking (char) : " + markings);
        System.out.println("Are orange Cats cute? (boolean) : " + isOrangeCatCute);
        System.out.println("Chaotic/Energy level (short) : " + energyLevel);
        System.out.println("Evolutionary History (int) : " + historicalOrigins + "+");
        System.out.println("Level of silliness (float) : " + silliness + "%");
        System.out.println("Cuteness level (double) : " + cuteness + "%");
        System.out.println("Popularity (long) : " + popularity);
    }
}
