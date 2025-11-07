package com.package2;

import com.package1.Demo1;

public class Demo3 extends Demo1{
	public void disp() {
		System.out.println("im from demo3: "+a);
		System.out.println("im from demo3: "+b);
		//System.out.println(c);
		// c we can't access outside the package even though class
		//extends also wont access of c;
		//either we have to declare c as protected we will access
		
		//private also wont access
		//System.out.println(d);
	}
public static void main(String args[]) {
	Demo3 d3= new Demo3();
	d3.disp();
	
	//creating object to demo1 outside the package we can't access
	//the protected modifier
	//in extend only we able to access protect;
	//this is demo1 class for creating an object it will access the all
	//if we print this we get all variables
	Demo1 d1 = new Demo1();
	d1.disp();
		
	
	
}
}
