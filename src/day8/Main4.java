package day8;
import java.util.Scanner;
public class Main4 
{
	int age;
	String name;
	Main4(int a,String str)
	{
		age=a;
		name=str;
	}
	void display() 
	{
		System.out.println(age +" "+name);
	}
	public static void main(String[] args) 
	{
		Main4 obj = new Main4(5,"Vignesh");
		obj.display();
	}
}