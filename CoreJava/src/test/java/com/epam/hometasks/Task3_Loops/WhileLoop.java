package com.epam.hometasks.Task3_Loops;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class WhileLoop {
    public static void main(String[] args) {

        Logger logger = LogManager.getLogger(WhileLoop.class);

        int rows = 5, startNumber = 0;

        logger.info("Printing Pattern 1 with While Loop");
        System.out.println("Printing Pattern 1 with While Loop");
        printPatternOne(rows, startNumber);
        logger.info("Printing Pattern 2 with While Loop");
        System.out.println("Printing Pattern 2 with While Loop");
        printPatternTwo(rows, startNumber);
        logger.info("Printing Pattern 3 with While Loop");
        System.out.println("Printing Pattern 3 with While Loop");
        printPatternThree(rows, startNumber);
    }

    private static void printPatternOne(int rows, int number) {
        int i = 1;
        while (i <= rows) {
            int j = 1;
            while (j <= i) {
                System.out.print(number + " ");
                ++number;
                j++;
            }

            System.out.println();
            i++;
        }
    }

    private static void printPatternTwo(int rows, int number) {
        int i = 1;
        while (i <= rows) {
            int j = 1;
            while (j <= i) {
                System.out.print(number + " ");
                number += 2;
                j++;
            }

            System.out.println();
            i++;
        }
    }

    private static void printPatternThree(int rows, int number) {
        int i = 1;
        while (i <= rows) {
            int j = 1;
            while (j <= i) {
                System.out.print(number + " ");
                number += 3;
                j++;
            }

            System.out.println();
            i++;
        }
    }


}

