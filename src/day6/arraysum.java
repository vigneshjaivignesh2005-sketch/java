package day6;
import java.util.Scanner;
public class arraysum {
	public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter number of rows: ");
	        int r = sc.nextInt();
	        System.out.print("Enter number of columns: ");
	        int c = sc.nextInt();
	        int[][] arr = new int[r][c];
	        int sum = 0;
	        System.out.println("Enter the elements of the array:");
	        for (int i = 0; i < r; i++) {
	            for (int j = 0; j < c; j++) {
	                System.out.print("Element [" + i + "][" + j + "]: ");
	                arr[i][j] = sc.nextInt();
	                sum += arr[i][j];
	            }
	        }
	        System.out.println("Sum of all elements: " + sum);
	        }
	}