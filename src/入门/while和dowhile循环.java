package 入门;
import java.util.Scanner;
public class while和dowhile循环 {
    public static void main(String[] args) {
//        double i=0.1,sum=0;
//        while (i<=8844430){
//            i=i*2;
//            System.out.println(i);
//            sum++;
//        }System.out.println(sum);
//        回文数
        Scanner sc=new Scanner(System.in);
//        int x=sc.nextInt();
//        int sum=x,result=0;
//        while (x!=0){
//            result=result*10+x%10;
//            x/=10;
//        }
//        System.out.println(result);
//        if (result==sum) System.out.println(true);
//        else System.out.println(false);

//        不用/,%求两数的商和余数
//        int cs= sc.nextInt();
//        int bcs= sc.nextInt();
//        int s=0,ys=0;
//        while (cs>=bcs){
//            cs-=bcs;
//            ys=cs;
//            s++;
//        }
//        System.out.println("这两数的余数是:"+ys);
//        System.out.println("这两数的商是:"+s);
        int ss=sc.nextInt();
        for (int i = 2; i < ss; i++) {
            if (ss % i==0){
                System.out.println(ss+"不是素数");
                break;
            }
            else {
                System.out.println(ss+"是素数");
                break;
            }
        }
    }

}
