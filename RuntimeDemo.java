package com.codegnan.oopexamples;
import java.util.Date;
public class RuntimeDemo {

	public static void main(String[] args) {
	 Runtime r=Runtime.getRuntime();
	 System.out.println("Total memory of the heap:"+r.totalMemory());
	 System.out.println("Free memory of the heap:"+r.freeMemory());
	 for(int i=0;i<10;i++) {
		 Date d= new Date();
		 
	 }
		System.out.println("Free Memory of the Heap:"+r.freeMemory());
		r.gc();
		System.out.println("Free Memory of the Heap:"+r.freeMemory());
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
