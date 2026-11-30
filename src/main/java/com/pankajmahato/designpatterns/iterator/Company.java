package com.pankajmahato.designpatterns.iterator;

import java.util.List;

public class Company implements Aggregate<Employee> {

    List<Employee> employees;

    public Company(List<Employee> employees) {
        this.employees = employees;
    }

    @Override
    public Iterator<Employee> getIterator() {
        return new EmployeeIterator(employees);
    }
}
