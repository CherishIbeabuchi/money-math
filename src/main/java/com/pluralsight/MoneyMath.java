package com.pluralsight;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class MoneyMath {
    public static void main(String[] args) {

        float floatly = 0; // Store money using float

        double doublely = 0; // Store money using double
        BigDecimal bigDecimal = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

        // Add 0.10 ten times and display results
        for (int i = 0; i < 10; i++) {
            floatly += .10;
            System.out.println("Float " + floatly);

            doublely += .10;
            System.out.println("Double " + doublely);
            bigDecimal = bigDecimal.add(new BigDecimal(".10"));
            System.out.println("big Decimal " + bigDecimal);

        }
        // Add 0.10 one thousand more times
        for (int i = 0; i < 1000; i++) {
            floatly += .10;

            doublely += .10;

            bigDecimal = bigDecimal.add(new BigDecimal(".10"));
            }

        // Display the final values
        System.out.println("Float " + floatly);
        System.out.println("Double " + doublely);
        System.out.println("big Decimal " + bigDecimal);
        }
    }

