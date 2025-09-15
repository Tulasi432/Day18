package com.codegnan.oopexamples;

public class Coffee {

            String coffee_Type;
			String size;
			boolean Sugar_Preference;
			public Coffee(String coffee_Type, String size, boolean sugar_Preference) {
				//super();
				this.coffee_Type = coffee_Type;
				this.size = size;
				Sugar_Preference = sugar_Preference;
			}
			public void displayOrder() {
				System.out.println("=====Coffe Order Details======");
				System.out.println("Coffe Type : "+this.coffee_Type);
				System.out.println("Size : "+this.size);
				System.out.println("Sugar_Preference : "+this.Sugar_Preference);
				
			

		

	}

}
