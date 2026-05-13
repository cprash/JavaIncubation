package com.epam.HomeTasks.Task01_Hometask_Lambda_Expressions;

public class Employee {
    int no;
    String name;

    public Employee(int no, String name){
        this.no=no;
        this.name=name;
    }

    @Override
    public String toString(){
        return "Employee [Num="+no+",Name="+name+"] ";
    }

}
