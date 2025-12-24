import java.util.Scanner;
public class Finalvelocity{
	public static void main(String[] args){
		float u,a,t,finalVelocity;
		float v,s;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the velocity:");
		u=sc.nextFloat();
		System.out.println("enter the acceleration:");
		a=sc.nextFloat();
		System.out.println("enter the time:");
		t=sc.nextFloat();
		v=u+a*t;
		s=u+a*t*t;
		System.out.println("velocity is:"+v);
		System.out.println("distance is:"+s);
	}
}
		