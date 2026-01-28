package ch04;

public class ForNested {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for (int i = 1; i <= 9; i++) {          // 곱해지는 수 (행)
            for (int dan = 2; dan <= 9; dan++) { // 단 (열)
                System.out.print(dan + "x" + i + "=" + (dan * i) + "\t");
            }
            System.out.println(); // 한 줄 끝나면 줄바꿈
        }

	}

}
