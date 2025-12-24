import java.util.Scanner;
public class ASCIIvalue{
	public static void main(String[] args){
		char a;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the character:");
		a=sc.next().charAt(0);
		
		System.out.println("ASCII value is:"+(int)a);
	}
}