package com.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;


class Student implements Comparable<Student>{
	private int roll;
	private String name;
	private int mark;
	public Student(int roll, String name, int mark) {
		super();
		this.roll = roll;
		this.name = name;
		this.mark = mark;
	}
	@Override
	public String toString() {
		return "Student [roll=" + roll + ", name=" + name + ", mark=" + mark + "]";
	}
	public int getMark() {
		return mark;
	}
	@Override
	public int compareTo(Student obj) {
		return Integer.compare(this.mark, obj.mark);
	}
	
}

public class StudentSorting {
	public static void main(String[] args) {
		List<Student> li=new ArrayList<Student>();
		Student s1=new Student(1,"Prabhu",89);
		Student s2=new Student(2,"Bharat",68);
		Student s3=new Student(3,"Pritam",92);
		li.add(s1);
		li.add(s2);
		li.add(s3);		
		Collections.sort(li);
//		for(Student s:li) {
//			System.out.println(s);
//		}
		Iterator<Student> i=li.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
	}
}
