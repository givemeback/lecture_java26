package day01;

import java.util.Scanner;

public class While01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int sum = 0; // 누적 합계를 담을 변수
        
        System.out.print("숫자를 입력하세요 : ");
        int num = sc.nextInt(); // 첫 번째 숫자 입력
        
        // 입력받은 숫자가 0이 아닌 동안 반복
        while (num != 0) {
            sum += num; // sum = sum + num (입력받은 값을 누적)
            
            System.out.print("숫자를 입력하세요 : ");
            num = sc.nextInt(); // 다음 숫자 입력 받기
        }
        
        // 0을 입력해 반복문을 탈출한 후 총합 출력
        System.out.println("지금까지 입력한 숫자의 합은 " + sum + "입니다.");
        
        sc.close();
    }
}