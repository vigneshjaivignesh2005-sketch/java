 package day8;
import java.util.Scanner;
public class staticmethod {
	static {
		System.out.println("Mount Zion");
	}
	int a=10;
	static String s="Vignesh";
	public void method(String s) {
		System.out.println(s);
	}
	public static void main(int a) {
		System.out.println(a);
	}
	public static void main(String[] args) {
		staticmethod a=new staticmethod();
		a.method(s);
		staticmethod.s="Naveen";
		a.method(s);
		main(69);
	}
}