package 入门;

public class StringBuilder方法 {
    public static void main(String[] args) {
//         创建对象
        StringBuilder sb = new StringBuilder();
//        添加字符串+链式编程
        sb.append("aaa").append("bbb").append("ccc");
//        反转字符串
        sb.reverse();
//         获取字符串长度
        System.out.println(sb.length());
        System.out.println(sb);
//        将StringBuilder变回字符串
        String str = sb.toString();
        System.out.println(sb);
    }

}
