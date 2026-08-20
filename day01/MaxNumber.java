package day01;

import java.util.Scanner;

public class MaxNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("세 개의 숫자를 입력하세요 : ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		
		int max = a;
		
		if (b > max) {
			max = b;
		}
		
		if (c > max) {
			max = c;
		}
		
		System.out.println("가장 큰 수는 " + max + "입니다.");
		
		sc.close();
	}
}
