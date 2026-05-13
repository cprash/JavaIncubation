package com.epam.hometasks.Task3_Loops;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ForLoop {
    public static void main(String[] args) {

        Logger logger= LogManager.getLogger(ForLoop.class);

        int rows = 5, startNumber = 0;

        logger.info("Printing Pattern 1 with For Loop");
        System.out.println("Printing Pattern 1 with For Loop");
        printPatternOne(rows, startNumber);
        logger.info("Printing Pattern 2 with For Loop");
        System.out.println("Printing Pattern 2 with For Loop");
        printPatternTwo(rows, startNumber);
        logger.info("Printing Pattern 3 with For Loop");
        System.out.println("Printing Pattern 3 with For Loop");
        printPatternThree(rows, startNumber);
    }

    private static void printPatternOne(int rows, int number) {

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(number + " ");
                ++number;
            }

            System.out.println();
        }
    }

    private static void printPatternTwo(int rows, int number) {

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(number + " ");
                number += 2;
            }

            System.out.println();
        }
    }

    private static void printPatternThree(int rows, int number) {

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(number + " ");
                number += 3;
            }

            System.out.println();
        }
    }


}

