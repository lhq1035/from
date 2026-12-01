package 入门;

import java.util.Scanner;

public class 素数 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        primeNumber(101, 200);

    }

    public static void primeNumber(int from, int to) {
//        判断开头范围到结束范围里面的素数有多少个并打印出来
        int sum = 0;
        for (int i = from; i <= to; i++) {
            boolean flag = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                sum++;
                System.out.println(i);
            }
        }
        System.out.println("一共有"+sum+"个素数");
    }
}

