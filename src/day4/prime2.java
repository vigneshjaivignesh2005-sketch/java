package day4;
import java.util.Scanner;
public class prime2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		int count=0;
		if(a==0||a==1)
		{
			System.out.println("Not a prime");
		}
		else
		{
			for(int i=2;i<=a;i++)
			{
				if(a%i==0)
				{
					System.out.println("Prime");
				}
			}
		}
	}

}
