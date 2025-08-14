package day7;
import java.util.Scanner;
public class uptolow{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		for(int i=0;i<s.length();i++){
			if(s.charAt(i)>97) {
				System.out.print((char)(s.charAt(i)-32));
			}else {
				System.out.print((char)(s.charAt(i)+32));
			}
		}
	}
}