package day8;
import java.util.Scanner;
public class Main5 {
	int age;
	String name;
	Main5(int age,String name)
	{
		this.age=age;
		this.name=name;
	}
	void display()
	{
		System.out.println(age+" "+name);
	}
	public static void main(String[] args) {
		Main5 obj = new Main5(5,"Vignesh");
		obj.display();
	}
}