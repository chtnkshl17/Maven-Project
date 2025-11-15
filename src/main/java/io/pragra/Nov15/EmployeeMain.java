package io.pragra.Nov15;

import java.util.ArrayList;
import java.util.List;

public class EmployeeMain {

    public static void main(String[] args) {

        List<Employee> list = new ArrayList<>();

        list.add(new Employee(101, "Chetan", "Kumar", 12345678));
        list.add(new Employee(102,"Ahanjit", "Singh", 1345665));
        list.add(new Employee(103,"Simranjeet", "Singh", 1356665));


        System.out.println(list);
    }
}
