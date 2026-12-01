package 练习1;
import java.util.Scanner;
public class 字符串对称 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        StringBuilder sb=new StringBuilder();
        sb.append(str).reverse();
        String result=sb.toString();
        if (result.equals(str)){
            System.out.println("该字符串为对称字符");
        }
        else{
            System.out.println("该字符串不对称");
        }

    }
}
