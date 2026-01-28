package ch03.sec01;

import java.util.Scanner;

public class ArithmeticOp {
	
	public static void main(String[] args) {
		System.out.print("나머지: " + 10 % 3);
		
		// 사용자 입력 (Scanner 사용)
        Scanner sc = new Scanner(System.in);

        int kor, eng, math, total;
        float average;

        System.out.print("국어점수 입력 : ");
        kor = sc.nextInt();

        System.out.print("수학점수 입력 : ");
        math = sc.nextInt();

        System.out.print("영어점수 입력 : ");
        eng = sc.nextInt();

        total = kor + eng + math;
        average = total / 3.0f;

        System.out.println("총점 : " + total);
        System.out.println("평균 : " + average);

        sc.close(); // 인스턴스 종료
	}
}
