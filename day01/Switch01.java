package day01;

import java.util.Scanner;

public class Switch01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("숫자를 입력하세요 : ");
        int num = sc.nextInt();
        
        // 숫자를 2로 나눈 나머지(0 또는 1)를 switch의 조건으로 사용
        switch (num % 2) {
            case 0:
                System.out.println("짝수입니다.");
                break; // case를 탈출하기 위해 반드시 필요
            case 1:
                System.out.println("홀수입니다.");
                break;
            default:
                System.out.println("잘못된 입력입니다.");
                break;
        }
        
        sc.close();
    }
}