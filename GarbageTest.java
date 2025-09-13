package com.codegnan.oopexamples;

public class GarbageTest {
	protected void finalize() {
		System.out.println("Garbage Collector called finalize method");
	}

	public static void main(String[] args) {
		GarbageTest obj=new GarbageTest();
		obj=null;
		System.out.println("Requesting Garbage Collection...");
		System.gc();
		System.out.println("End of Main");
		
		
		
		
		
		

	}

}
