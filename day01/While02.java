package day01;

import java.util.Scanner;

public class While02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int choice = 1; // 반복을 유지하기 위한 변수 (1: 계속, 0: 멈춤)
        
        while (choice == 1) {
            System.out.print("숫자를 입력하세요 : ");
            int num = sc.nextInt();
            
            // 짝수/홀수 판별
            if (num % 2 == 0) {
                System.out.println(">> 짝수입니다.");
            } else {
                System.out.println(">> 홀수입니다.");
            }
            
            // 계속할 것인지 물어보기
            System.out.print("계속 하시겠습니까? (0-멈춤/1-계속) : ");
            choice = sc.nextInt();
        }
        
        System.out.println("프로그램이 종료되었습니다.");
        sc.close();
    }
}