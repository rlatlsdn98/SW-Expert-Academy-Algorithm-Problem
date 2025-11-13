package algorithm;


import java.util.Scanner;

public class problem2012 {

	public static void main(String[] args) {
		/*
		   아래의 메소드 호출은 앞으로 표준 입력(키보드) 대신 input.txt 파일로부터 읽어오겠다는 의미의 코드입니다.
		   여러분이 작성한 코드를 테스트 할 때, 편의를 위해서 input.txt에 입력을 저장한 후,
		   이 코드를 프로그램의 처음 부분에 추가하면 이후 입력을 수행할 때 표준 입력 대신 파일로부터 입력을 받아올 수 있습니다.
		   따라서 테스트를 수행할 때에는 아래 주석을 지우고 이 메소드를 사용하셔도 좋습니다.
		   단, 채점을 위해 코드를 제출하실 때에는 반드시 이 메소드를 지우거나 주석 처리 하셔야 합니다.
		 */
		//System.setIn(new FileInputStream("res/input.txt"));

		/*
		   표준입력 System.in 으로부터 스캐너를 만들어 데이터를 읽어옵니다.
		 */
		Scanner sc = new Scanner(System.in);
		
		for(int k = 0; k < 10; k++) {
			int T;
			T=sc.nextInt();
			int[] arr = new int[T];
			for(int i = 0; i < T; i++) {
				arr[i] = sc.nextInt();
			}
			/*
			   여러 개의 테스트 케이스가 주어지므로, 각각을 처리합니다.
			 */

			int result = 0;
			for (int i = 2; i < arr.length-2; i++) {
				// 중앙이 최대값인지 검증
				int[] temp = {arr[i]-arr[i-2], arr[i]-arr[i-1], arr[i]-arr[i+1], arr[i]-arr[i+2]};
				int min = temp[0];
				for (int num : temp) {
					if(num <= min) {
						min = num;
					}
				}
				if(min > 0) {
					result += min;
				}
			}
			System.out.println("#" + (k+1) + " " + result);
		}
	}
}
