package ch03.sec01;

public class OverflowEx {
	
	public static void main(String[] args) {
		int x = 1000000; // 10^6
		int y = 1000000; // 10^6
		
		int z = x * y; // int 범위 벗어남
		 
		System.out.println(z);
	}
}
