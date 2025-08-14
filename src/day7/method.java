package day7;
import java.util.Scanner;
public class method {
	public String display()
	{
		String name="Vignesh";
		return name;
	}
	public static void main(String[] args) {
		method obj=new method();
		String res=obj.display();
		System.out.println(res);
		}
	}