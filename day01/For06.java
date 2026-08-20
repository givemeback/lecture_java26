package day01;

public class For06 {

    public static void main(String[] args) {
        
        // 바깥쪽 반복문: 2단부터 9단까지
        for (int dan = 2; dan <= 9; dan++) {
            System.out.println("[ 구구단 " + dan + "단 ]");
            
            // 안쪽 반복문: 각 단마다 1부터 9까지 곱하기
            for (int i = 1; i <= 9; i++) {
                int result = dan * i;
                System.out.println(dan + " x " + i + " = " + result);
            }
            
            System.out.println(); // 단과 단 사이에 빈 줄을 띄워주기 위함
        }
    }
}