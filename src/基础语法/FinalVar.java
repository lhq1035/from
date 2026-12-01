package 基础语法;

/**
 * FinalVar类是一个演示final关键字的示例类
 * 该类展示了如何在Java中使用final变量
 */
public class FinalVar {
    // 定义一个final常量，一旦赋值后不能被修改
    final int FINAL_VALUE = 100;
    // 定义一个final静态常量，通常用于表示不变的配置
    static final double PI = 3.14159;
    /**
     * 这是一个演示final变量的方法
     * @param num 一个整数参数
     */
    public void showFinal(int num) {
        // final局部变量，在方法内部定义，赋值后不能修改
        final int temp = num * 2;
        System.out.println("Final value: " + FINAL_VALUE);
        System.out.println("PI value: " + PI);
        System.out.println("Temp value: " + temp);
    }
}
