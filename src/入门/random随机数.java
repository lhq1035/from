package 入门;
import java.util.Random;
import java.util.Scanner;
public class random随机数 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Random r=new Random();
//        int num1=r.nextInt(1,101);
//        System.out.println(num1);
//        while(true){
//            int num2= sc.nextInt();
//            if (num1>num2) System.out.println("小了");
//            else if (num1<num2) System.out.println("大了");
//            else {
//                System.out.println("猜对了");
//                break;
//            }
//        }

//        五位数验证码前四位随机大写字母最后一位数字
//        int letter2=r.nextInt(0,9);
//        String result="";
//        char c=' ';
//        for (int i = 0; i < 4; i++) {
//            int letter1=r.nextInt(51);
//            if (letter1<26){
//                c=(char)('a'+letter1);
//            }
//            else if (letter1>=26){
//                c=(char)('A'+(letter1-26));
//            }
//            result=(String) (result+c);
//        }
//        System.out.println(result+letter2);
        int a[]=new int[6];
        for (int i = 0; i < 6; i++) {
            int fs=r.nextInt(0,101);
             a[i]=fs;
            System.out.println(a[i]);
        }
        System.out.println();
        int max=a[0];
        int min=a[0];
        int pj=0;
        for (int i = 1; i < 6; i++) {
            if(max<a[i]){
                max=a[i];
            }
            else if (min>a[i]){
                min=a[i];
            }
        }
        for (int i = 0; i < 6; i++) {
            if (a[i]<max && a[i]>min){
                System.out.println(a[i]);
                pj=pj+a[i];
            }
        }
        System.out.println(pj/(a.length-2));
    }
}
