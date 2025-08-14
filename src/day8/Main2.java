package day8;
import java.util.Scanner;
public class Main2 {
	int rollno = 55;
	String name = "Akash";
	static String collegename = "Zion";
	void display(int a,String name) {
		System.out.println(a+" "+name+" "+collegename);
	}
	public static void show(int a) 
	{
		Main.collegename = "Mount Zion";
		System.out.println(a+" "+collegename);
	}
	public static void main(String[] args) {
		Main2.show(55);
		Main obj = new Main();
		obj.display(65,"Akash");
	}
}