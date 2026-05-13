package com.epam.HomeTasks.Task01_Hometask_Lambda_Expressions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.function.Function;

public class Q2SecondBiggestNumber {
    private static Integer secondBiggestNum(ArrayList arrayList) {
        Function<ArrayList<Integer>, Integer> function = (arr) -> {
            Collections.sort(arr);
            return arr.get(arr.size() - 2);
        };
        return function.apply(arrayList);
    }

    public static void main(String[] args) {
        ArrayList<Integer> arrLst = new ArrayList<>();
        Scanner arrSize = new Scanner(System.in);
        Scanner nextInt = new Scanner(System.in);

        System.out.println("Enter Array Size");
        int size = arrSize.nextInt();
        System.out.println("Enter " + size + " numbers.");
        for (int i = 0; i < size; i++) {
            arrLst.add(nextInt.nextInt());
        }
        System.out.println("Second Largest Number : " + secondBiggestNum(arrLst));

    }


}
