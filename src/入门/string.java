package 入门;

public class string {
    public static void main(String[] args) {
        String a="abc";
        String b=new String("abc");
        System.out.println(a==b);
//      结果比较完全一样为ture;否则为false.
        System.out.println(a.equals(b));
//      不区分大小写的比较一样为ture;否则为false.
        System.out.println(a.equalsIgnoreCase(b));
    }
}
