package day4;
import java.util.Scanner;
public class armstrong {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int num=a;
		int arm=num;
		int r=0;
		while(a!=0) {
			a/=10;
			r+=1;
			}int sum=0;
			while(num!=0) {
				sum=sum+(int)(Math.pow((num%10),r));
				num=num/10;
			}if(sum==arm) {
				System.out.println("Armstrong");
			}
			else {
				System.out.println("NOT Armstrong");
			}
		}
	}

