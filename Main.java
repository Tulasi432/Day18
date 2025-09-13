package com.codegnan.oopexamples;

public class Main {

	public static void main(String[] args) {
		//object creation
		Box mybox1=new Box(1.0,2.0,3.0);
		
		
		double vol;
		vol=mybox1.height*mybox1.depth*mybox1.width;
		System.out.println("Volume of Box1 is : "+vol);
		
		Box mybox2=new Box(5.0,2.0,3.0);
		
		vol=mybox2.height*mybox2.width*mybox2.depth;
		System.out.println("Box 2 Volume:"+vol);

	}

}
