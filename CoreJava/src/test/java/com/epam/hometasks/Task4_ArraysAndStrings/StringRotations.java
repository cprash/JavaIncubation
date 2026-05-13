package com.epam.hometasks.Task4_ArraysAndStrings;

public class StringRotations {
    public static void main(String[] args) {
        String first = "Rahul";
        String second = "luhar";
        StringBuilder builder =new StringBuilder(second);

        if(first.equalsIgnoreCase(String.valueOf(builder.reverse())))
            System.out.println("Strings are rotations of each other");
        else System.out.println("Strings are not rotations");

    }
}
