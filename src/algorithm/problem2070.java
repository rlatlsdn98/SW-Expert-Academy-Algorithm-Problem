package algorithm;

import java.util.Scanner;

public class problem2070 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();   // 테스트 케이스 개수

        for (int i = 1; i <= T; i++) {
            int firstNum = sc.nextInt();
            int secondNum = sc.nextInt();

            char result;
            if (firstNum > secondNum) {
                result = '>';
            } else if (firstNum == secondNum) {
                result = '=';
            } else {
                result = '<';
            }

            // 바로바로 출력 (배열 사용 X)
            System.out.println("#" + i + " " + result);
        }

        sc.close();
    }

}
