import java.util.Scanner;
public class SimpleCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two number:");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		System.out.println("Enter a operator:(+,-,*,/)");
		char op=sc.next().charAt(0);
		switch(op) {
		case '+':
			System.out.println("Result ="+(num1+num2));
			break;
		case '-':
			System.out.println("Result ="+(num1-num2));
			break;
		case '*':
			System.out.println("Result ="+(num1*num2));
			break;
		case '/':
			System.out.println("Result ="+(num1/num2));
			break;
		}
	}

}
