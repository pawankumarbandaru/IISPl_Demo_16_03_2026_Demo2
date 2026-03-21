package com.iispl.utility;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.iispl.entity.Student;

public class StudentUtility {
	public static void main(String[] args) {
		List<Student> studentList = new ArrayList<Student>();
		
		studentList.add(new Student("Pawan", 23));
		studentList.add(new Student("Kumar", 22));
		studentList.add(new Student("Satya", 25));
		studentList.add(new Student("Venkat", 20));
		studentList.add(new Student("Ram", 27));
		
		System.out.println("Choose the way to sort");
		System.out.println("1. By name");
		System.out.println("Choose the way to sort");
		System.out.println("1. By Surname");
		System.out.println("Choose the way to sort");
		System.out.println("1. By Lastname");
		Collections.sort(studentList, (s1,s2) -> s1.getSname().compareTo(s2.getSname()));
		studentList.forEach(s -> System.out.println(s.getSname()));
		
		System.out.println("\n");
		
		System.out.println("2. By Age");
		Collections.sort(studentList, (s1,s2) -> s1.getSage() - s2.getSage());
		studentList.forEach(s -> System.out.println(s.getSage()));
	}
}
