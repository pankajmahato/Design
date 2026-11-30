package com.pankajmahato.designpatterns.iterator;

import java.util.ArrayList;
import java.util.List;

public class Runner {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Alice", 10000.0));
        employees.add(new Employee("Bob", 20000.0));
        employees.add(new Employee("Charlie", 30000.0));

        Company company = new Company(employees);
        Iterator<Employee> iterator = company.getIterator();

        double totalSalary = 0;
        while (iterator.hasNext()) {
            totalSalary += iterator.next().getSalary();
        }

        System.out.println("Total Salary: " + totalSalary);
    }
}
