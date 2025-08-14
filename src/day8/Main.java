package day8;
import java.util.Scanner;
public class Main {
	int rollno = 55;
	String name = "Akash";
	static String collegename = "Zion";
	void display(int a,String name) {
		System.out.println(a+" "+name+" "+collegename);
	}
	public static void main(String[] args) {
		Main obj = new Main();
		//System.out.println(obj.rollno);
		//System.out.println(Main.collegename);
		Main.collegename = "Mount";
		obj.display(55,"Akash");
		obj.display(56,"Ajay");
		obj.display(57,"Aswin");
		obj.display(58,"Arjun");
	}
}
