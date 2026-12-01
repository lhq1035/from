package 练习1;

import java.util.Scanner;

public class 遍历字符串并统计 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串");
        String s = sc.next();
        int bigcount = 0;
        int smallcount = 0;
        int count = 0;
        int other = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                bigcount++;
            } else if (c >= 'a' && c <= 'z') {
                smallcount++;
            } else if (c >= '0' && c <= '9') {
                count++;
            } else {
                other++;
            }
        }
        System.out.println("输入的字符串"+s+",大写字母出现"+bigcount+"次,"+"小写字母出现"+smallcount+"次," +
                "数字出现"+count+"次,"+"其他字符出现"+other+"次");
    }
}
