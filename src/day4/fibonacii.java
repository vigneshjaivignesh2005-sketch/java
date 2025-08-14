package day4;
import java.util.Scanner;
public class fibonacii {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int m=0,n=1;
		System.out.print(m+" "+n+" ");
		for(int i=0;i<a;i++)
		{
			int x=m+n;
			System.out.print(x+" ");
			m=n;
			n=x;
			}
		}

	}

