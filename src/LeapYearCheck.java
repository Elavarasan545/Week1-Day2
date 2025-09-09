import java.util.Scanner;
public class LeapYearCheck {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter The Year:");
		int year=sc.nextInt();
		String Y=(year%400==0)?"leap year":(year%4==0)?"leap year":"not leap year";
		System.out.println(Y);
		sc.close();
	}

}
