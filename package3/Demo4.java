package com.package3;
import com.package1.Demo1;
public class Demo4 {
	public void disp() {
		Demo1 d = new Demo1();
		//without creating object to the demo1 we can't able to access
		//and we have to import the demo1 located package name;
		System.out.println("im from Demo4:"+d.a);
		//even though we can only access to the public modifier only;
		// if you want to see uncomment the below statements;
//		System.out.println(d.b);
//		System.out.println(d.c);
//		System.out.println(d.c);
	}
public static void main(String args[]) {
	Demo4 d4 = new Demo4();
	d4.disp();
	
	Demo1 d1 = new Demo1();
	d1.disp();
		
	
}
}
