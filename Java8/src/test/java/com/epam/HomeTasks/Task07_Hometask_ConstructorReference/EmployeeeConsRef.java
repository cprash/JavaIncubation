package com.epam.HomeTasks.Task07_Hometask_ConstructorReference;

@FunctionalInterface
public interface EmployeeeConsRef {
    Employeee get(String name,String acct,float salary);
}
