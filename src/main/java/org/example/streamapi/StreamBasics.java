package org.example.streamapi;

import java.util.List;

public class StreamBasics {

    public static void main(String[] args){
        System.out.println(getList());
    }

    public static List<String> getList(){
        List<Employees> employees = List.of(
                new Employees("Ann","IT",5000,30),
                new Employees("Bob","HR",2000,34),
                new Employees("Cid","IT",6000,40),
                new Employees("Dan","Sales",3500,30)
        );

        List<String> output = employees.stream()
                .filter(e->e.dept().equals("IT"))
                .filter(e->e.salary()>4000)
                .map(s->s.name())
                .sorted()
                .toList();

        return output;
    }

}



// This includes , getter , setter, toString(), equals(), hasCode() everything
record Employees(String name, String dept, double salary, int age){}