package 入门;
import java.lang.Math;

public class Mathtest {
/**
 * 这是一个演示Java中Math类常用方法的示例程序
 * 该程序展示了Math类中各种数学运算方法的使用
 */
    public static void main(String[] args) {
        // 打印-10的绝对值
        System.out.println(Math.abs(-10));
        // 返回小于等于10.11的最大整数值（向下取整）
        System.out.println(Math.floor(10.11));
        // 返回大于等于10.11的最小整数值（向上取整）
        System.out.println(Math.ceil(10.11));
        // 返回10.11的四舍五入值
        System.out.println(Math.round(10.11));
        // 返回16的平方根
        System.out.println(Math.sqrt(16));
        // 返回2的3次方（2³）
       System.out.println(Math.pow(2, 3));
       // 返回随机数（0.0到1.0之间）
        System.out.println(Math.random());

    }
}
