import java.util.Scanner;
public class CharacterCheck{
	public static void main(String[] args){
		char ch;
		int ascii;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the character");
		ch=sc.next().charAt(0);
		ascii=ch;
		if(ascii>=48 && ascii<=57){
			System.out.println("digit");
		}
		else if(ascii >=65 && ascii<=90){
			System.out.println("uppercase");
		}
		else if(ascii>=97 && ascii<=122){
			System.out.println("lowercase");
		}
		else{
			System.out.println("Special character");
		}
	}
}



			