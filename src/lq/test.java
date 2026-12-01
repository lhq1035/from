package lq;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.util.TimeZone;
// 1:无需package
// 2: 类名必须Main, 不可修改

public class test {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        //在此输入您的代码...
        long time=scan.nextLong();
        Date date = new Date(time);
        SimpleDateFormat ft = new SimpleDateFormat ("HH:mm:ss");
        ft.setTimeZone(TimeZone.getTimeZone("US"));
        System.out.println(ft.format(date));
        scan.close();
    }
}
