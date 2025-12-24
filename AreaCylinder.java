import java.util.Scanner;
public class AreaCylinder{
	public static void main(String[] args){
		float r,h,area,volume;
		float pi=3.14f;
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the radius:");
		r=sc.nextFloat();
		System.out.println("enter the height");
		h=sc.nextFloat();
		
		area=(2*pi*r*r)+(2*pi*r*h);
		volume=pi*r*2*h;
		System.out.println("surface area is:"+area);
		System.out.println("volume is:"+volume);
	}
}