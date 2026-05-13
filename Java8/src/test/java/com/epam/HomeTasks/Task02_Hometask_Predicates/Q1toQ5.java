package com.epam.HomeTasks.Task02_Hometask_Predicates;

import java.util.ArrayList;
import java.util.function.Predicate;

public class Q1toQ5 {
    public static void testCondition(Predicate<Product> productPredicate, ArrayList<Product> arrayList) {
        for (Product prod : arrayList)
            if (productPredicate.test(prod))
                System.out.println(prod.getName());
    }

    public static void main(String[] args) {
        ArrayList<Product> arr = new ArrayList<Product>();
        arr.add(new Product("Fan", 50, "Electronics", "A"));
        arr.add(new Product("Car", 2000, "Automobile", "B"));
        arr.add(new Product("Computer", 250, "Electronics", "C"));

        Predicate<Product> pred1 = product -> product.getPrice() > 1000;
        Predicate<Product> pred2 = product -> product.getCategory().equalsIgnoreCase("Electronics");
        Predicate<Product> pred3 = product -> product.getPrice() > 100;
        Predicate<Product> pred4 = product -> product.getPrice() < 100;

        System.out.println("Question1 :");
        testCondition(pred1, arr);
        System.out.println("Question2 :");
        testCondition(pred2, arr);
        System.out.println("Question3 :");
        testCondition(pred3.and(pred2), arr);
        System.out.println("Question4 :");
        testCondition(pred3.or(pred2), arr);
        System.out.println("Question5 :");
        testCondition(pred4.and(pred2), arr);

    }
}
