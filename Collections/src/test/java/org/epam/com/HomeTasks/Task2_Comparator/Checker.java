package org.epam.com.HomeTasks.Task2_Comparator;

import java.util.Comparator;

public class Checker implements Comparator<Player> {
    @Override
    public int compare(Player o1, Player o2) {
        int flag=0;
        if (o1.getScore() > o2.getScore())
            flag = -1;
        else if (o1.getScore() < o2.getScore())
            flag = 1;
        else if (o1.getScore() == o2.getScore()) {
            flag = o1.getName().compareTo(o2.getName());
        }
        return flag;

    }

}
