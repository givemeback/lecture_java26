package day01;

import java.util.Scanner;

public class For05 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("양의 숫자를 입력하세요 : ");
        int num = sc.nextInt();
        
        // 입력받은 숫자가 양수가 아닐 동안 계속 다시 입력받기
        while (num <= 0) {
            System.out.print("양의 숫자가 아닙니다. 다시 입력하세요 : ");
            num = sc.nextInt();
        }
        
        int sum = 0; // 합계를 저장할 변수
        
        // 1부터 입력받은 양수까지 합계 구하기
        for (int i = 1; i <= num; i++) {
            sum += i;
        }
        
        // 결과 출력
        System.out.println("1부터 " + num + "까지의 합은 " + sum + "입니다.");
        
        sc.close();
    }
}