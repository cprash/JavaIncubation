package com.epam.HomeTasks.Task01_Hometask_Lambda_Expressions;

import java.util.Scanner;
import java.util.function.BiFunction;

public class Q3Rotations {
    private static boolean isRotation(String strng1, String strng2) {
        BiFunction<String, String, Boolean> function = (str1, str2) -> {
            StringBuilder stringBuilder = new StringBuilder(str2);
            String reverseStr = stringBuilder.reverse().toString();
            return reverseStr.equalsIgnoreCase(str1);
        };

        return function.apply(strng1, strng2);
    }

    public static void main(String[] args) {
        Scanner scanner1 = new Scanner(System.in);
        System.out.println("Enter String 1 :");
        String str1 = scanner1.nextLine();

        Scanner scanner2 = new Scanner(System.in);
        System.out.println("Enter String 2 :");
        String str2 = scanner2.nextLine();

        if (isRotation(str1, str2))
            System.out.println("The Strings are exact rotations of each other.");
        else System.out.println("The String are not rotations.");

    }

}
