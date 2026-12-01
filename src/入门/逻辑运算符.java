package 入门;

import java.util.Scanner;

public class 逻辑运算符 {
    public static void main(String[] args) {
////        &逻辑与
//        System.out.println(true & true);
//        System.out.println(true & false);
//        System.out.println(false & true);
//        System.out.println((false & false)+"\n");
////        &&短路与(当左边结果能确定表达式最终结果,那么右边就不会进行参与)(左边是false直接跳过)
//        System.out.println(true && true);
//        System.out.println(true && false);
//        System.out.println(false && true);
//        System.out.println((false && false)+"\n");
////        |逻辑或
//        System.out.println(true | true);
//        System.out.println(true | false);
//        System.out.println(false | true);
//        System.out.println((false | false)+"\n");
////        ||短路或(当左边结果能确定表达式最终结果,那么右边就不会进行参与)(左边是true直接跳过)
//        System.out.println(true || true);
//        System.out.println(true || false);
//        System.out.println(false || true);
//        System.out.println(false || false);
////        ^逻辑异或
//        System.out.println(true ^ true);
//        System.out.println(true ^ false);
//        System.out.println(false ^ true);
//        System.out.println((false ^ false)+"\n");
////        !逻辑非
//        System.out.println(!true);
//        System.out.println(!false);
////      三元运算符
//        Scanner sc=new Scanner(System.in);
//        int a=sc.nextInt();
//        int b=sc.nextInt();
//        System.out.println(a==b?true:false);
        int a = 150, b = 210, c = 165;
        System.out.println(a > b & a > c ? a : b > c ? b : c);
    }
}
