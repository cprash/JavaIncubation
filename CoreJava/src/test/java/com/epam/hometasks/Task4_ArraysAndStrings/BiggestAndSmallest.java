package com.epam.hometasks.Task4_ArraysAndStrings;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BiggestAndSmallest {
    public static void main(String[] args) {

        Logger logger = LogManager.getLogger(MissingNumber.class);

        int a[] = {1, 3, 4, 6, 30, 5, 15};
        int max = a[0];
        int min = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max)
                max = a[i];
            if (a[i] < min)
                min = a[i];
        }

        logger.info("Found out Biggest and Smallest Numbers");
        System.out.println("Maximum :" + max);
        System.out.println("Minimum :" + min);
    }
}
