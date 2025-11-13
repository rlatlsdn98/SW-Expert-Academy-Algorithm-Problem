package algorithm;

import java.util.Scanner;

public class problem2068 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for(int i=0; i<T; i++) {
			int result = 0;
			for(int j=0; j<10; j++) {
				int num = sc.nextInt();
				if(num >= result) {
					result = num;
				}
			}
			System.out.println("#" + (i+1) + " " + result);
		}
		sc.close();
	}

}
