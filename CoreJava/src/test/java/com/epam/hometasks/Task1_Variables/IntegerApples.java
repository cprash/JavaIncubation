package com.epam.hometasks.Task1_Variables;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class IntegerApples {

    Logger logger = LogManager.getLogger(IntegerApples.class);
    private final int applesDaniel = 3;
    private final int applesAmber = 2;

    private int totalApples() {
        logger.info("Daniel has " + applesDaniel + " apples");
        logger.info("Amber has " + applesAmber + " apples");
        logger.info("Calculating Total Apples");
        return applesDaniel + applesAmber;
    }

    public static void main(String[] args) {
        System.out.println("Total Apples Daniel and Amber have " + new IntegerApples().totalApples());

    }
}
