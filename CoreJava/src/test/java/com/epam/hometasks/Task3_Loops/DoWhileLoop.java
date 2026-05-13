package com.epam.hometasks.Task3_Loops;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DoWhileLoop {
    public static void main(String[] args) {

        Logger logger = LogManager.getLogger(DoWhileLoop.class);

        int rows = 5, startNumber = 0;

        logger.info("Printing Pattern 1 with Do While Loop");
        System.out.println("Printing Pattern 1 with Do While Loop");
        printPatternOne(rows, startNumber);
        logger.info("Printing Pattern 2 with Do While Loop");
        System.out.println("Printing Pattern 2 with Do While Loop");
        printPatternTwo(rows, startNumber);
        logger.info("Printing Pattern 3 with Do While Loop");
        System.out.println("Printing Pattern 3 with Do While Loop");
        printPatternThree(rows, startNumber);
    }

    private static void printPatternOne(int rows, int number) {
        int i = 1;
        do {
            int j = 1;
            do {
                System.out.print(number + " ");
                ++number;
                j++;
            } while (j <= i);

            System.out.println();
            i++;
        } while (i <= rows);
    }

    private static void printPatternTwo(int rows, int number) {
        int i = 1;
        do {
            int j = 1;
            do {
                System.out.print(number + " ");
                number += 2;
                j++;
            } while (j <= i);

            System.out.println();
            i++;
        } while (i <= rows);
    }

    private static void printPatternThree(int rows, int number) {
        int i = 1;
        do {
            int j = 1;
            do {
                System.out.print(number + " ");
                number += 3;
                j++;
            } while (j <= i);

            System.out.println();
            i++;
        } while (i <= rows);
    }


}

