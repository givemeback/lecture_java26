package day01;

import java.util.Scanner;

public class CoinExchange {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("금액 입력(100원 단위): ");
		int money = sc.nextInt();
		
		int coin500 = money / 500;
		
		int remainder = money % 500;
		
		int coin100 = remainder / 100;
		
		System.out.println("동전의 수 >");
		System.out.println("500원짜리 = " + coin500 + "개");
		System.out.println("100원짜리 = " + coin100 + "개");
		
		sc.close();
	}
}
