package com.epam.HomeTasks.Task01_Hometask_Lambda_Expressions;


import java.util.Scanner;
import java.util.function.Function;

public class Q1Pallindrome {
    private static boolean isPallindrome(String strng) {
        Function<String, Boolean> function = (str) -> {
            StringBuilder stringBuilder = new StringBuilder(str);
            String reverseStr = stringBuilder.reverse().toString();
            return reverseStr.equalsIgnoreCase(str);
        };

        return function.apply(strng);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter String to be checked :");
        String str = scanner.nextLine();

        if (isPallindrome(str))
            System.out.println("The String is a Pallindrome");
        else System.out.println("The String is not a Pallindrome");

    }

}
