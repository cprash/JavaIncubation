package com.epam.hometasks.Task1_Variables;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FloatApples {

    Logger logger=LogManager.getLogger(FloatApples.class);
    private final float applesDaniel = 3.5F;
    private final float applesAmber = 2.5F;

    private float totalApples()
    {   logger.info("Daniel has "+applesDaniel+" apples");
        logger.info("Amber has "+applesAmber+" apples");
        logger.info("Calculating Total Apples");
        return applesDaniel + applesAmber;
    }

    public static void main(String[] args) {
        System.out.println("Total Apples Daniel and Amber have " + new FloatApples().totalApples());

    }
}
