package day01;

import java.util.Scanner; // 키보드 입력을 위해 필수

public class Swap {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("변수 a에 넣을 숫자 입력: ");
        int a = sc.nextInt();
        
        System.out.print("변수 b에 넣을 숫자 입력: ");
        int b = sc.nextInt();
        
        // 숫자를 서로 맞바꾸는 로직 (temp 변수 활용)
        int temp = a;
        a = b;
        b = temp;
        
        System.out.println();
        System.out.println("Swapping 결과>");
        System.out.println("변수 a의 값 = " + a);
        System.out.println("변수 b의 값 = " + b);
        
        sc.close(); // 사용한 Scanner를 닫아줍니다.
    }
}