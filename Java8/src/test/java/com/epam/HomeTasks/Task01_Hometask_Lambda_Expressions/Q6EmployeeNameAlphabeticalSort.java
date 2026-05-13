package com.epam.HomeTasks.Task01_Hometask_Lambda_Expressions;

import java.util.ArrayList;
import java.util.Collections;

public class Q6EmployeeNameAlphabeticalSort {
    public static void main(String[] args) {
        ArrayList<Employee> arr = new ArrayList<Employee>();
        arr.add(new Employee(600, "Rahul"));
        arr.add(new Employee(200, "Jio"));
        arr.add(new Employee(300, "Manoj"));
        arr.add(new Employee(200, "Sri"));

        Collections.sort(arr, (e1, e2) -> {

            return e1.name.compareTo(e2.name);
        });

        System.out.println("Alphabetical Sort on Name : \n" + arr);
    }
}
