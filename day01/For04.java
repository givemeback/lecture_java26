package day01;

import java.util.Scanner;

public class For04 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("숫자를 입력하세요 : ");
        int num = sc.nextInt(); // 예: 6 입력
        
        long factorial = 1; // 곱셈 결과를 누적할 변수 (숫자가 커질 수 있으므로 long 사용)
        
        // 1부터 입력받은 숫자까지 1씩 증가하며 곱하기
        for (int i = 1; i <= num; i++) {
            factorial *= i; // factorial = factorial * i
        }
        
        // 결과 출력
        System.out.println(num + "! = " + factorial);
        
        sc.close();
    }
}