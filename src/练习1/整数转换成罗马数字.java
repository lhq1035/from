package 练习1;
import java.util.Scanner;
public class 整数转换成罗马数字 {
    public static void main(String[] args) {
            String arr[]={"","I","II","III","IV","V","VI","VII","VIII","IX"};
            String a[]={"0","1","2","3","4","5","6","7","8","9"};
            Scanner sc=new Scanner(System.in);
            String str=sc.next();

    }

    public static boolean check(String str){
        if (str.length()<9){
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char c=str.charAt(i);
            if (c < '0'||c > '9'){
                return false;
            }
        }
        return true;
    }


}
