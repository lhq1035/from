package 基础语法;

public class StringBuilderTest {
/**
 * 演示StringBuilder类的使用和容量特性
 * 创建了三个不同的StringBuilder对象并展示它们的初始内容和容量
 */
//    deleteCharAt(int index)	StringBuilder	删除 StringBuilder 中指定位置的 char
//    indexOf()	int	返回子字符串首次出现在该字符串中的索引
//    capacity()	int	返回当前容量
//    charAt(int index)	char	返回序列中指定索引的 char 值
//    toString()	String	返回序列数据的 string 格式
    public static void main(String[] args){
    // 创建一个空的StringBuilder对象，默认容量为16
        StringBuilder s1 = new StringBuilder();
    // 向s1中追加字符串"java"
        s1.append("java");
    // 创建一个容量为5的StringBuilder对象
        StringBuilder s2 = new StringBuilder(5);
    // 使用字符串"shiyanlou"创建StringBuilder对象，初始容量为字符串长度+16
        StringBuilder s3 = new StringBuilder("shiyanlou");
    // 输出s1的内容和容量
        System.out.println("s1:" + s1.toString() + "\tcap:" + s1.capacity());
    // 输出s2的内容和容量
        System.out.println("s2:" + s2.toString() + "\tcap:" + s2.capacity());
    // 输出s3的内容和容量
        System.out.println("s3:" + s3.toString() + "\tcap:" + s3.capacity());
    }
}

