package 入门;
import java.util.Scanner;
public class switch语句 {
    public  static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
//        int week = sc.nextInt();
//        switch (week){
//            case 1:
//                System.out.println("星期一跑步");
//                break;
//            case 2:
//                System.out.println("星期二游泳");
//                break;
//            case 3:
//                System.out.println("星期三慢走");
//                break;
//            case 4:
//                System.out.println("星期四单车");
//                break;
//            case 5:
//                System.out.println("星期五拳击");
//                break;
//            case 6:
//                System.out.println("星期六爬山");
//                break;
//            case 7:
//                System.out.println("星期七吃一顿");
//                break;
//            default:
//                System.out.println("输入错误");
//        }
        System.out.println("请输入星期(case穿透):");
        int xq = sc.nextInt();
        switch (xq) {
            case 1, 2, 3, 4, 5 -> System.out.println("工作日");
            case 6, 7 -> System.out.println("休息日");
            default -> System.out.println("没有这个星期");
        }
    }

}
