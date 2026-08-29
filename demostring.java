package day5;
import java.util.HashSet;
public class demostring{
public static void main(String[]args){
	String s1 ="HELLO";
	String s2="hello";
	String s3=new String("HELLO");
	String s4=new String("HELLO");
	System.out.println("s1==s2:"+(s1==s2));
	System.out.println("s1.equals(s2):"+s1.equals(s2));
	System.out.println();
	System.out.println("s1==s3:"+(s1==s3));
	System.out.println("s1.equals(s2):"+s1.equals(s3));
	System.out.println();
	System.out.println("s3==s4:"+(s3==s4));
	System.out.println("s3.equals(s4):"+s1.equals(s4));
	}
}