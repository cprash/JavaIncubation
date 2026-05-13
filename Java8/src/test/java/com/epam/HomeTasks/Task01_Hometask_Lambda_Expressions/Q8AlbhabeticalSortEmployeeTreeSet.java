package com.epam.HomeTasks.Task01_Hometask_Lambda_Expressions;

import java.util.TreeMap;
import java.util.TreeSet;

public class Q8AlbhabeticalSortEmployeeTreeSet {
    public static void main(String[] args) {

        TreeSet<Employee> arr = new TreeSet<>((e1, e2) -> {
            return e1.name.compareTo(e2.name);
        });

        arr.add(new Employee(600, "Rahul"));
        arr.add(new Employee(200, "Jio"));
        arr.add(new Employee(300, "Manoj"));
        arr.add(new Employee(200, "Sri"));


        System.out.println("After desc Sort on name: \n" + arr);

    }
}
