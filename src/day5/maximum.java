package day5;
import java.util.Scanner;
public class maximum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		for(int i=0;i<arr.length;i++) {
			int a=sc.nextInt();
			arr[i]=a;
			}
		System.out.print("MAX:");int max=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(max<arr[i]) {
				max=arr[i];	
				}
			}
		System.out.println(max);
			}
	}	