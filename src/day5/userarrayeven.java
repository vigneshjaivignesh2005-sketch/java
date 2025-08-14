package day5;
import java.util.Scanner;
public class userarrayeven {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				System.out.print("Enter Size:");
				int size=sc.nextInt();
				int arr[]=new int[size];
				for(int i=0;i<arr.length;i++) {
					int a=sc.nextInt();
					arr[i]=a;
							
				}System.out.println("ARRAY");
				for(int i=0;i<arr.length;i++) {
					if(i%2==0)
					{
					System.out.print(arr[i]+" ");
					}
					}
			}
		}