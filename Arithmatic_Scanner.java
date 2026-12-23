import java.util.*;
class Arithmatic_Scanner
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter first number:");
		int num1=sc.nextInt();
		
		System.out.print("Enter second number:");
		int num2=sc.nextInt();
		
		int add=num1+num2;
		int sub=num1-num2;
		int mul=num1*num2;
		int div=num1/num2;
		
		System.out.print("Addition:"+add+"\nSubstraction:"+sub+"\nMultiplication:"+mul+"\nDivision:"+div);
	}
}