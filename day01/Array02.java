package day01;

import java.util.Scanner;

public class Array02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("학생 수 : ");
        int count = sc.nextInt(); // 학생 수 입력 (예: 5)
        
        // 입력받은 학생 수 크기만큼 배열 생성
        int[] scores = new int[count];
        
        System.out.print(count + "명의 성적 : ");
        // 1. 성적을 입력받아 배열에 저장하는 반복문
        for (int i = 0; i < scores.length; i++) {
            scores[i] = sc.nextInt();
        }
        
        int sum = 0;
        // 2. 배열에 저장된 성적의 합계를 구하는 반복문
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        
        // 평균 구하기 (정수 나눗셈 방지를 위해 double형으로 계산하거나 형변환 활용)
        double average = (double) sum / scores.length;
        
        // 결과 출력
        System.out.println(">> 합계 : " + sum);
        System.out.println(">> 평균 : " + (int)average); // 예시 화면처럼 정수 형태로 출력하고 싶다면 형변환
        
        sc.close();
    }
}