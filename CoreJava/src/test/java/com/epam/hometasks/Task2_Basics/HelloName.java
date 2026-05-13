package com.epam.hometasks.Task2_Basics;

//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;

public class HelloName {
    public static void main(String[] args) {
        // Logger logger= LogManager.getLogger(HelloName.class);
        String name = args[0];
        //logger.info("Reading Arguement from commandline");
        System.out.println("Hello " + name);
    }
}
