package day01;

import java.util.Scanner;

public class star {

    public static void main(String[] args) {
        int num = 5;

        System.out.println("--- Star 01 ---");
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        System.out.println("\n--- Star 02 ---");
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= num - i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        System.out.println("\n--- Star 03 ---");
        for (int i = 1; i <= num; i++) {
            // 1. 공백 출력 (num - i 개 만큼)
            for (int j = 1; j <= num - i; j++) {
                System.out.print(" ");
            }
            // 2. 별 출력 (i 개 만큼)
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("\n--- Star 04 ---");
        for (int i = 1; i <= num; i++) {
            // 1. 공백 출력 (i - 1 개 만큼)
            for (int j = 1; j <= i - 1; j++) {
                System.out.print(" ");
            }
            // 2. 별 출력 (num - i + 1 개 만큼)
            for (int j = 1; j <= num - i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        System.out.println("\n--- Star 05 ---");
        for (int i = 1; i <= num; i++) {
            // 1. 공백 출력
            for (int j = 1; j <= num - i; j++) {
                System.out.print(" ");
            }
            // 2. 별 출력 (2 * i - 1 개)
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("\n--- Star 06 ---");
        for (int i = 1; i <= num; i++) {
            // 1. 공백 출력 (행이 늘어날수록 공백 증가)
            for (int j = 1; j <= i - 1; j++) {
                System.out.print(" ");
            }
            // 2. 별 출력 (2 * (num - i) + 1 개)
            for (int j = 1; j <= 2 * (num - i) + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}