import java.util.Scanner;
public class Cuboid{
	public static void main(String[] args){
		int l,b,h;
		int volume,surfaceArea;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the length,breadth,height of cuboid:");
		l=sc.nextInt();
		b=sc.nextInt();
		h=sc.nextInt();
		
		surfaceArea=2*(l*b+l*h+b*h);
		volume=l*h*b;
		System.out.println("surface area of cuboid is:"+surfaceArea);
		System.out.println("volume of cuboid is:"+volume);
	}
}