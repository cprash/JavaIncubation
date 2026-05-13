package org.epam.com.HomeTasks;

import java.util.ArrayList;
import java.util.Scanner;

public class Task1_ArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();
        ArrayList<Integer> list4 = new ArrayList<>();
        ArrayList<Integer> list5 = new ArrayList<>();

        list1.add(44);list1.add(74);list1.add(96);list1.add(23);
        list2.add(47);list2.add(60);
        list3.add(50);list3.add(78);list3.add(44);
        list4.add(12);
        list5.add(46);list5.add(11);list5.add(99);list5.add(100);

        ArrayList<ArrayList<Integer>> listOfLists = new ArrayList<>();
        listOfLists.add(list1);
        listOfLists.add(list2);
        listOfLists.add(list3);
        listOfLists.add(list4);
        listOfLists.add(list5);

        Scanner yth = new Scanner(System.in);
        Scanner xth = new Scanner(System.in);
        Scanner continueFlag = new Scanner(System.in);

        int position;
        int row;

        do{
            System.out.println("Enter the yth position ??");
            position=yth.nextInt();
            System.out.println("Enter the xth row ??");
            row=xth.nextInt();

            try{
                System.out.println(listOfLists.get(row-1).get(position-1));
            }
            catch (Exception e){
                System.out.println("Error !!!");
            }
            System.out.println("Do you want to try again y/n??");

        }while (continueFlag.nextLine().equalsIgnoreCase("y"));
        
    }
}
