package day7;
import java.util.Scanner;
public class stringbuffer {
	StringBuffer sb = new StringBuffer("Hello") {
	System.out.println(sb);
	sb.append(",World!");
	System.out.println(sb);
	sb.insert(5,"Java");
	System.out.println(sb);
	sb.delete(5,10);
	}
}