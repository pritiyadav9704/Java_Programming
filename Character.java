import java.util.Scanner;
public class Character{
	public static void main(String[] args){
		char ch,a,b;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the character");
		ch=sc.next().charAt(0);
		a=++ch;
		System.out.println("next character is:"+a);
		b=--ch;
		b=--ch;
		
		System.out.println("previous character is:"+b);
	}
}
		
		
		