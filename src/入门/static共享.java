package 入门;

public class static共享 {
    public static void main(String[] args) {
//        static 叫做静态变量,被这个类所有对象共享. 随着类的加载而加载,优先于对象的存在.
//        调用方式:1.类名调用(推荐)2.对象名调用
//        静态方法只能访问静态变量,非静态可以访问静态方法和变量,静态变量没有this关键字
        phone p1=new phone();
        p1.name="苹果";
        phone p2=new phone();
        System.out.println(phone.name +p2.name);
        p2.name="安卓";
        System.out.println(phone.name +p2.name);
    }

}
