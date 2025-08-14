package day3;
import java.io.*;
import java.util.*;

	public class assignment {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int x = sc.nextInt();
	        int y = sc.nextInt();
	        double s = sc.nextDouble();
	        double r = sc.nextDouble();
	        double l = sc.nextDouble();

	        if (s > r && (2 * s) < r) {
	            System.out.println("Invalid Input");
	        } else {
	            double soloCost = x * s;
	            double roundCost = y * r;
	            double totalCost = soloCost + roundCost;

	            if (totalCost > l) {
	                System.out.println("Monthly Pass");
	            } else {
	                System.out.println("Solo Trail + Roundabout Ride");
	            }
	        }
	    }
	}

