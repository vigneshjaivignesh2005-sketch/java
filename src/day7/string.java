package day7;
import java.util.Scanner;
public class string {
	public static void main(String[] args) {
		String str=" naveen ";
		String str1="naveen";
		String str2=new String("Naveen");
		String str3=new String("Yellow");
		System.out.println(str==str1);
		System.out.println(str.equals(str2));
		System.out.println(str.equalsIgnoreCase(str3));
		System.out.println(str.length());
		System.out.println(str);
		System.out.println(str.trim().length());
		System.out.println(str.length());
		System.out.println(str);
		String word[]=str.split(" ");
		for(String var:word) {
			System.out.println(var);
		}
		System.out.println(str3.substring(5));
		System.out.println(str3.contains("Kir"));
		System.out.println(str3.endsWith("cs"));
		System.out.println(str3.charAt(3));
		System.out.println(str3.concat("Gether"));
		}

}
