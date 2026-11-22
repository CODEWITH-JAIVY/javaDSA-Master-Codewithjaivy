package com.slidingwindow ;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Student  implements  Comparable <Student>  {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int compareTo(Student st  ) {
        return Integer.compare(this.id , st .id ) ;
    }

    @Override
    public String toString() {
        return id + " " + name;
    }

    public static void main(String[] args) {
        Student s1 = new Student(101, "Rahul");
        Student s2 = new Student(102, "Rahul");
        Student s3 = new Student(103, "Rahul");
        Student s4 = new Student(108, "Rahul");
        Student s5 = new Student(107, "Rahul");
        Student s6 = new Student(106, "Rahul");
        Student s7 = new Student(105, "Rahul");
        Student s8 = new Student(104, "Rahul");


//       Student arr[]  ={s1 , s2 , s3,s4 , s5 , s6 , s7 , s8  } ;
//        Arrays.sort(arr);
//        for(Student st  : arr  ) {
//            System.out.println(st);
//        }

//        Given a list of integers, find all even numbers, square them, sort them, and return a list


        List<Integer> list = new ArrayList<>();
         list.add(1) ;
         list.add(2) ;
         list.add(3) ;
         list.add((4)) ;
         list.add(5) ;
         list.add(6) ;

          List<Integer> ans = list.stream()
                 .filter( n -> n % 2 == 0  )
                 .map(n-> n * n )
                 .sorted()
                 .collect(Collectors.toList()) ;

          for(int val : ans ){
              System.out.println(val);
          }


    }
}