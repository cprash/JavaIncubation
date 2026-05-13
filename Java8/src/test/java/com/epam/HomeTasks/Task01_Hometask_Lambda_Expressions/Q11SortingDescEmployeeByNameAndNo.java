package com.epam.HomeTasks.Task01_Hometask_Lambda_Expressions;

import java.util.ArrayList;
import java.util.Collections;

public class Q11SortingDescEmployeeByNameAndNo {

        public static void main(String[] args) {
            ArrayList<Employee> arr = new ArrayList<Employee>();
            arr.add(new Employee(600,"Rahul"));
            arr.add(new Employee(200,"Jio"));
            arr.add(new Employee(300,"Manoj"));
            arr.add(new Employee(200,"Sri"));

            System.out.println("Before Sort: \n"+arr);

            Collections.sort(arr,(e1,e2)->{
                if(e1.no<e2.no)
                    return +1;
                else if (e1.no>e2.no)
                    return -1;
                else return 0;
            });
            System.out.println("After desc Sort on no: \n"+arr);

            Collections.sort(arr,(e1,e2)->{
                if(e1.name.compareTo(e2.name)<0)
                    return +1;
                else if (e1.name.compareTo(e2.name)>0)
                    return -1;
                else return 0;
            });
            System.out.println("After desc Sort on name: \n"+arr);



        }


}
