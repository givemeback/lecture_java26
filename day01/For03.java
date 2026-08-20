package day01;

import java.util.Scanner;

public class For03 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("숫자를 입력하세요 : ");
        int dan = sc.nextInt(); // 예: 3 입력
        
        System.out.println("[ 구구단 " + dan + "단 ]");
        
        // 1부터 9까지 1씩 증가하며 반복
        for (int i = 1; i <= 9; i++) {
            int result = dan * i;
            System.out.println(dan + " x " + i + " = " + result);
        }
        
        sc.close();
    }
}