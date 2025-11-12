package com.package1;

public class Demo2 extends Demo1 {
	public void disp() {
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		//System.out.println(d);//this one we cant access;
		
		//after creating getters and setters we can access
		//System.out.println(getD());
	}
public static void main(String args[]) {
	Demo2 d2 = new Demo2();
	d2.disp();
}

}
