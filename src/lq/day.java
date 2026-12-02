package lq;

import java.util.Scanner;

public class day {
    // 定义一个静态整型数组arry，用于存储每个月的天数，默认为平年
    static int[] arry={31,28,31,30,31,30,31,31,30,31,30,31};
    public static void main(String[] args) {
        // 创建Scanner对象，用于接收用户输入
        Scanner sc=new Scanner(System.in);
        // 无限循环，持续接收用户输入，直到输入0 0 0为止
        while (true){
           // 读取输入的年、月、日
           int y=sc.nextInt();
           int m=sc.nextInt();
           int d=sc.nextInt();
           // 如果输入的年、月、日都为0，则退出循环
           if (y==0&&m==0&&d==0)break;
           // 判断是否为闰年：能被4整除但不能被100整除，或者能被400整除
           // 如果是闰年，2月有29天；否则为28天
           if ((y%4==0&&y%100!=0)||(y%400==0)){
               arry[1]=29;
           }
           else{
               arry[1]=28;
           }
           // 初始化变量num，用于存储累计的天数
           int num=0;
           // 遍历从1月到输入月份的前一个月，累加每个月的天数
            for (int i = 0; i < m-1; i++) {
                num+=arry[i];
            }
           // 输出累计天数加上输入的天数，即该日期是该年的第几天
            System.out.println(num+d);
        }

    }
}
