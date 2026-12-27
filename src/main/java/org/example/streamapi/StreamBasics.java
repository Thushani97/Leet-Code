package org.example.streamapi;

import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class StreamBasics {

    public static void main(String[] args){
//        System.out.println(getList());
//        System.out.println(countWords(new String[]{"banana","mango","apple","tomato"}));
//        elementRun();
        createStreams();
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

    public static long countWords(String[] arr){
        return Arrays.stream(arr)
                .filter(x->x.length()>5)
//                .map(String::toUpperCase) // x->x.toUpperCase()
                .count();

    }

//    Element runs once through the list
    public static void elementRun(){
//         Stream.of("one","two","three")
//                .filter(x->{
//                    System.out.println("Filter :"+ x);
//                    return true;
//                })
//                .map(x->{
//                    System.out.println("map:"+x);
//                    return x.toUpperCase();
//                }).count();

//        System.out.println(count);

        Optional<Integer> firstSquareOver50 = Stream.iterate(1, n -> n + 1) // infinite
                .map(n ->{
                    System.out.println("value of n: "+n);
                return n*n;} )
                .filter(n -> {
                    System.out.println("n: "+n);
                    return n > 30;})
                .findFirst(); // Optional[64]

        System.out.println(firstSquareOver50);
    }

    public static void createStreams(){
//        IntStream.of(1,2,3).forEach(x-> System.out.println(x));
//        LongStream.of(12335465,764487,89889898).forEach(x-> System.out.println(x));

        List<String> stringList = Arrays.asList("one","two");
        long count =stringList.stream().count();

        Set<Integer> integerSet = Set.of(1,2,3);
//        integerSet.stream().forEach(System.out::println);

//        IntStream.range(1,5).forEach(System.out::println);
//        IntStream.rangeClosed(1,5).forEach(System.out::println);


//        Iteration through a Stream
        Stream.iterate(2,n->n*n)
                .limit(4)
                .forEach(x-> System.out.println(x));


        Stream.iterate(1,n->n<10, n->n+2)
                .forEach(x-> System.out.println(x));
    }
}



// This includes , getter , setter, toString(), equals(), hasCode() everything
record Employees(String name, String dept, double salary, int age){}