package 练习1;
import java.util.Scanner;
public class 字符串反转 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s= sc.next();
        String revered = rever(s);
        System.out.println(revered);
    }
    public static String rever(String str){
        for (int i = str.length()-1; i >=0; i--) {
            char c=str.charAt(i);
            System.out.print(c);
        }

        return "";
    }
}
