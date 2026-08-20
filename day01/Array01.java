package day01;

public class Array01 {

    public static void main(String[] args) {
        double[] gradeArr = { 90, 70, 80, 79, 82, 50, 70, 90, 89, 89 };
        
        double sum = 0; // 합계를 저장할 변수
        
        // 배열의 모든 요소를 순회하며 sum에 누적
        for (int i = 0; i < gradeArr.length; i++) {
            sum += gradeArr[i];
        }
        
        // 평균 구하기 (합계 / 배열의 전체 개수)
        double average = sum / gradeArr.length;
        
        // 결과 출력
        System.out.println(">> 합계: " + sum);
        System.out.println(">> 평균: " + average);
    }
}