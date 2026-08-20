package day01;

import java.util.Scanner;

public class OddEven02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("숫자를 입력하세요 : ");
        int num = sc.nextInt();
        
        // 1. 양수인지 검사
        if (num > 0) {
            // 2. 양수인 경우 안에서 짝/홀 판별
            if (num % 2 == 0) {
                System.out.println("짝수입니다.");
            } else {
                System.out.println("홀수입니다.");
            }
        } else {
            // 3. 양수가 아닐 경우
            System.out.println("양수가 아닙니다.");
        }
        
        sc.close();
    }
}