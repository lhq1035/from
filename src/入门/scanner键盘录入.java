package 入门;

import java.util.Scanner;
public class scanner键盘录入 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("请分别输入两个整数");
        int a=sc.nextInt();
        int b=sc.nextInt();
        boolean c= (a==6 || b==6)||(a+b)%6==0;
        System.out.println(c);
    }
}
