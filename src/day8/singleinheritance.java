package day8;
import java.util.Scanner;
class singleinheritance {
	void property()
	{
		System.out.println("House,Lands,Money");
	}
}
class Son extends singleinheritance
{
	void show()
	{
		System.out.println("Bike");
	}
}
public class Main
{
public static void main(String[] args) 
    {
	Son obj=new Son();
	obj.property();
	}
}