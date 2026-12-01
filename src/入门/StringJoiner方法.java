package 入门;

import java.util.StringJoiner;

public class StringJoiner方法 {
    public static void main(String[] args) {
//        创建对象
        StringJoiner sj=new StringJoiner(",","[","]");
//        添加元素
        sj.add("aaa").add("bbb").add("ccc");
        System.out.println(sj);
//        打印元素位数
        System.out.println(sj.length());
//        转换成字符串
        String string = sj.toString();
        System.out.println(string);
    }

}
