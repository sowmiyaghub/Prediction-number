import java.util.Scanner;

import java.util.Scanner;
public class predict {
	public static void main(String[] args) {
		int num1;
		Scanner sowmi = new Scanner(System.in);
		System.out.println("Enter the num1:");
		num1=sowmi.nextInt();
		
		while(true) {
			System.out.println("Enter the num2:");
			int num2=sowmi.nextInt();
			int comparison;
			if(num2>num1) comparison=1;
			 else if(num2<num1) comparison=-1;
			 else comparison=0;
			switch(comparison) {
			case 1:
			System.out.println(num2+" greater than num1");
			break;
		
			case -1:
			System.out.println(num2+" smaller than num1");
			break;
			case 0:
		System.out.println("Prediction num1 is finded ");
				
			break;
			}
			if(comparison == 0)break;
		}
		
	}
}
