import java.util.Scanner;
public class Quadrant{
	public static void main(String[] args){
		int x,y;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the x coordinate");
		x=sc.nextInt();
		System.out.println("enter the y coordinate");
		y=sc.nextInt();
		if(x==0 && y==0){
			System.out.println("point lise at origin");
		}
		else if(x>0 && y>0){
			System.out.println("First Quadrant");
		}
		else if(x<0 && y>0){
			System.out.println("second Quadrant");
		}
		else if(x<0 && y<0){
			System.out.println("third Quadrant");
		}
		else if(x>0 && y<0){
			System.out.println("fourth Quadrant");
		}
		else if(y==0){
			System.out.println("on x axis");
		}
		else{
			System.out.println("on y axis");
		}
	}
}