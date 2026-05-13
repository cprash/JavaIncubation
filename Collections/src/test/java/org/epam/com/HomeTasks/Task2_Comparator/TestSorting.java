package org.epam.com.HomeTasks.Task2_Comparator;

import java.util.ArrayList;
import java.util.Collections;

public class TestSorting {
    public static void main(String[] args) {
        ArrayList<Player> players = new ArrayList<>();
        players.add(new Player("Rahul",50));
        players.add(new Player("Jyo",60));
        players.add(new Player("Tushar",50));
        players.add(new Player("Aditya",50));
        players.add(new Player("Isha",80));

        Collections.sort(players,new Checker());

        System.out.println(players);
    }
}
