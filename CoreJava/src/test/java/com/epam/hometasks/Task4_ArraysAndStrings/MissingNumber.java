package com.epam.hometasks.Task4_ArraysAndStrings;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;


public class MissingNumber {
    public static void main(String[] args) {

        Logger logger = LogManager.getLogger(MissingNumber.class);

        int a[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        ArrayList<Integer> integers = new ArrayList<>();
        for (int i = 1; i <= 100; i++)
            integers.add(i);


        for (int j = 0; j < a.length; j++) {
            integers.remove((Object) a[j]);
        }

        logger.info("Found out Missing Numbers");
        System.out.println("Missing numbers ::");
        System.out.println(integers);
    }
}
