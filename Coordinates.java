import java.util.Scanner;
public class Coordinates{
	public static void main(String[] args){
		double x1,x2,y1,y2,distance;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter x1:");
		x1=sc.nextDouble();
		System.out.println("enter x2:");
		x2=sc.nextDouble();
		System.out.println("enter y1:");
		y1=sc.nextDouble();
		System.out.println("enter y2:");
		y2=sc.nextDouble();
		distance=Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));
		System.out.println("Distance between two points is:"+distance);
	}
}


		
		