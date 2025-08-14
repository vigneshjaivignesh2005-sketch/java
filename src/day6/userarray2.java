package day6;
import java.util.Scanner;
public class userarray2 {
	public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.print("Enter no.of rows:");
			int r=sc.nextInt();
			System.out.print("Enter no.of columns:");
			int c=sc.nextInt();
			int arr[][]=new int[r][c];
			for(int i=0;i<r;i++) {
				for(int j=0;j<c;j++) {
					System.out.print("Enter value for arr["+i+"]["+j+"]:");
					arr[i][j]=sc.nextInt();
				} 
			}
			for(int i=0;i<r;i++) {
				if(i%2==0) {
				for(int j=0;j<c;j++) {
					System.out.print(arr[i][j]+" ");}
				System.out.println();}
				if(i%2!=0){
					for(int j=c-1;j>=0;j--) {
						System.out.print(arr[i][j]+" ");}
				}
				} 
			}
		}