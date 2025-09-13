package com.codegnan.oopexamples;

public class Person {
	String name;
	int age;
    //it is constructor
	 public Person(String name,int age) {
		 System.out.println("constructor");
		 this.name=name;
		 this.age=age;
	 }
	public static void main(String[] args) {
		Person p1=new Person("tulasi",20);
		
		System.out.println(p1.name+"----"+p1.age);
		Person p2=new Person("ravi",30);
		System.out.println(p2.name+"---"+p2.age);
		
		
		

	}

}
