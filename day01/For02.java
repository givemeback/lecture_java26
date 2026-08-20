package day01;

import java.util.Scanner;

public class For02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("5개의 숫자를 입력하세요.");
        
        int sum = 0; // 합계를 저장할 변수
        
        // 정확히 5번 반복하는 for문
        for (int i = 1; i <= 5; i++) {
            int num = sc.nextInt(); // 숫자 입력받기
            sum += num;             // 입력받은 숫자를 sum에 누적하기
        }
        
        // 결과 출력
        System.out.println("5개 숫자의 합은 " + sum + "입니다.");
        
        sc.close();
    }
}