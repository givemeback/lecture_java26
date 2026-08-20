package day01;

import java.util.Scanner;

public class DoWhile01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int sum = 0; // 합계를 저장할 변수
        int num;     // 숫자를 입력받을 변수
        
        // 무조건 일단 한 번 실행하고 봄
        do {
            System.out.print("숫자를 입력하세요 : ");
            num = sc.nextInt();
            sum += num; // 입력받은 숫자를 sum에 누적 (0을 더해도 합계에는 영향이 없음)
        } while (num != 0); // 입력된 숫자가 0이 아니면 다시 do 블록으로 올라감
        
        // 0을 입력해 반복문이 끝난 후 최종 합계 출력
        System.out.println("지금까지 입력한 숫자의 합은 " + sum + "입니다.");
        
        sc.close();
    }
}