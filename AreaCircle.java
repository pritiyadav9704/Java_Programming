import java.util.Scanner;
public class AreaCircle{
	public static void main(String[] args){
		float r;
		float area,circumference;
		float pi=3.14f;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the radius");
		r=sc.nextFloat();
		area=pi*r*r;
		circumference=2*pi*r;
		System.out.println("area of circle is:"+area);
		System.out.println("circumference of circle is:"+circumference);
	}
}
		
		