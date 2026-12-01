package 入门;
import java.util.Scanner;
public class subString截取 {
    public static void main() {
//        手机号隐藏
        String phoneNumber = "13123005345";
        String start=phoneNumber.substring(0,3);
        String end=phoneNumber.substring(7);
        String result=start+"****"+end;
        System.out.println(result);

//        身份证号码信息截取
        Scanner sc=new Scanner(System.in);
        String id=sc.next();
        String year =id.substring(6,10);
        String month =id.substring(10,12);
        String day =id.substring(12,14);
        System.out.println("人物基本信息");
        System.out.println("出生年月日:"+year+"年"+month+"月"+day+"日");
        char gender=id.charAt(16);
        int num=gender-48;
        if (num%2==0){
            System.out.println("性别为:女");
        }
        else {
            System.out.println("性别为:男");
        }
    }
}
