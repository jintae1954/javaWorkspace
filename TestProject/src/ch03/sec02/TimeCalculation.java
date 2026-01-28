package ch03.sec02;

import java.util.Scanner;

public class TimeCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("시간 입력 (초) : ");
		int inputSeconds = sc.nextInt();
		int seconds = inputSeconds % 60;
		int minutes = (inputSeconds / 60 ) % 60;
		int hours = inputSeconds / 60 / 60;
		
		System.out.println(inputSeconds + "초는 " + hours + "시간, " + minutes + "분, " + seconds + "초 입니다.");
		
		sc.close();
	}

}
