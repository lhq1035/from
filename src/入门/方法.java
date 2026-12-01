package 入门;
import java.util.Map;
import java.util.Scanner;
public class 方法 {
    public static void main(String[] args) {
//        int s1=s(4,5);
//        int s2=s(5,6);
//        if (s1>s2){
//            System.out.println("第一个长方形面积更大为"+s1);
//        }
//        else {
//            System.out.println("第二个长方形面积更大为"+s2);
//        }
//
//    }
//    public static int s(int a,int b){
//        int result=a*b;
//        return result;
//    }

//        ctrl+alt+ M自动抽取方法
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入机票的原价:");
        int ticket = sc.nextInt();
        System.out.println("请输入月份:");
        int month = sc.nextInt();
        System.out.println("请输入头等舱或经济舱(0:头等舱,1:经济舱):");
        int c = sc.nextInt();
        if (month>=5 && month<=10){
            int result=price(ticket,c,0.9,0.85);
            System.out.println(result);
        }
        else if (month>=1 && month<=4||month>=11 && month<=12) {
            int result=price(ticket,c,0.7,0.65);
            System.out.println(result);
        }
        else {
            System.out.println("月份输入有误");
        }

    }
    public static int price(int ticket,int c,double v0,double v1){
        if (c==0){
            ticket*=v0;
        }
        else if(c==1){
            ticket*=v1;
        }
        else{
            System.out.println("没有这个舱位");
        }
        return ticket;
    }
}
