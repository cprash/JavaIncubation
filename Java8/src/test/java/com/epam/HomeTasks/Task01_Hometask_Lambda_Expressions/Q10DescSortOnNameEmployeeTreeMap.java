package com.epam.HomeTasks.Task01_Hometask_Lambda_Expressions;

import java.util.*;

public class Q10DescSortOnNameEmployeeTreeMap {
    public static void main(String[] args) {
        TreeMap<Integer, Employee> tM = new TreeMap<>();

        tM.put(1, new Employee(600, "Rahul"));
        tM.put(2, new Employee(200, "Jio"));
        tM.put(3, new Employee(300, "Manoj"));
        tM.put(4, new Employee(200, "Sri"));

        LinkedList<Map.Entry<Integer, Employee>> tmEntries = new LinkedList<>(tM.entrySet());

        Collections.sort(tmEntries,(e1,e2)->{
            return e2.getValue().name.compareTo(e1.getValue().name);
        });

        LinkedHashMap<Integer, Employee> newMap = new LinkedHashMap<>();

        for(Map.Entry entry:tmEntries)
            newMap.put((Integer) entry.getKey(), (Employee) entry.getValue());

        System.out.println("Map with Desc Sort on Employee Name : \n"+newMap);

    }
}
