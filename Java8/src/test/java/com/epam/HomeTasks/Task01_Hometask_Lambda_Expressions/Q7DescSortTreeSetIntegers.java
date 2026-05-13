package com.epam.HomeTasks.Task01_Hometask_Lambda_Expressions;

import java.util.Collections;
import java.util.TreeSet;

public class Q7DescSortTreeSetIntegers {
    public static void main(String[] args) {
        TreeSet<Integer> treeSet = new TreeSet<>((i1, i2) -> {
            if (i1 < i2) return +1;
            else if (i1 > i2) return -1;
            else return 0;
        });

        treeSet.add(200);
        treeSet.add(300);
        treeSet.add(400);
        treeSet.add(500);
        treeSet.add(200);

        System.out.println("Reverse Order on TreeSet : \n"+treeSet);
    }
}
