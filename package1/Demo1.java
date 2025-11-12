package com.package1;

public class Demo1 {
	public int a=10;
	protected int b=20;
	int c=30;
	private int d=40;
	
	public void disp() {
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
	}
	public int getD() {
		return d;
	}

	public void setD(int d) {
		this.d = d;
	}
//for accessing private variable in other classes we have to use the
	//getter and setters then we will access
//see here we can access all the variables inside a class;
public static void main(String args[]) {
	Demo1 d1 = new Demo1();
	d1.disp();
}

}
