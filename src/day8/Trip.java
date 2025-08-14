package day8;
import java.util.Scanner;
public class Trip {
	String Location;
	String Food;
	int Price;
	public static void main(String[] args) {
	Trip t1=new Trip();;
	t1.Location="TRICHY";
	t1.Food="parrotta";
	t1.Price=50;
	System.out.println(t1.Location);
	System.out.println(t1.Food);
	System.out.println(t1.Price);
	System.out.println("");

	Trip t2=new Trip();;
	t2.Location="VARKALA";
	t2.Food="biriyani";
	t2.Price=130;
	System.out.println(t2.Location);
	System.out.println(t2.Food);
	System.out.println(t2.Price);
	System.out.println("");
	
	Trip t3=new Trip();;
	t3.Location="VAGAMAN";
	t3.Food="fried rice";
	t3.Price=100;
	System.out.println(t3.Location);
	System.out.println(t3.Food);
	System.out.println(t3.Price);
	System.out.println("");
	}
}