package org.epam.com.HomeTasks;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Task3_Map {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        TreeMap<String, String> phoneBook = new TreeMap<>();

        Scanner nameIn = new Scanner(System.in);
        Scanner phoneIn = new Scanner(System.in);

        System.out.println("Enter number of entries in Phone Book");
        int i1 = Integer.parseInt(String.valueOf(n.nextInt()));
        for (int i = 0; i < i1; i++) {
            System.out.println("Enter Name");
            String name = nameIn.nextLine();
            System.out.println("Enter Phone");
            String phone = nameIn.nextLine();
            phoneBook.put(name, phone);
        }
        System.out.println("Created a sorted Phone Book");
        System.out.println(phoneBook);

        Scanner searchIn = new Scanner(System.in);

        System.out.println("Enter a Person Name to Search");
        String searchPerson = searchIn.nextLine();

        boolean flagFound=false;

        for (Map.Entry entry : phoneBook.entrySet()) {
            if (searchPerson.equalsIgnoreCase((String) entry.getKey())) {
                System.out.println(entry.getKey());
                System.out.println(entry.getValue());
                flagFound=true;
                break;
            }
        }
        if(!flagFound)
        System.out.println("Number not found for the person");


    }
}
