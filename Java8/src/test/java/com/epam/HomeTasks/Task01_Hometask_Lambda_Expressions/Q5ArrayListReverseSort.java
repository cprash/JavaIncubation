package com.epam.HomeTasks.Task01_Hometask_Lambda_Expressions;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Q5ArrayListReverseSort {
    private static ArrayList<Integer> reverseSort(ArrayList<Integer> arrayList) {
        Collections.sort(arrayList, (i1, i2) -> {
            if (i1 < i2)
                return +1;
            else if (i1 > i2)
                return -1;
            else
                return 0;
        });
        return arrayList;
    }

    public static void main(String[] args) {
        Scanner size = new Scanner(System.in);
        Scanner nextInt = new Scanner(System.in);

        ArrayList<Integer> arrList = new ArrayList<>();

        System.out.println("Enter Size of Array :");
        int i = size.nextInt();
        System.out.println("Enter " + i + " Integers :");
        for (int j = 0; j < i; j++)
            arrList.add(nextInt.nextInt());

        System.out.println("Reverse Order : \n" + reverseSort(arrList));
    }
}
