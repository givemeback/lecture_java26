package day01;

import java.util.Scanner;

public class For01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("숫자를 입력하세요 : ");
        int num = sc.nextInt(); // 예: 10 입력
        
        int sum = 0; // 합계를 저장할 변수
        
        // 1부터 입력받은 숫자(num)까지 1씩 증가하며 반복
        for (int i = 1; i <= num; i++) {
            sum += i; // sum = sum + i
        }
        
        // 결과 출력
        System.out.println("1부터 " + num + "까지의 합은 " + sum + "입니다.");
        
        sc.close();
    }
}