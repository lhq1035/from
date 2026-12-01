package 基础语法;
/**
 * StringTest类
 * 这是一个用于演示字符串操作的测试类
 */
public class StringTest {
        public static void main(String[] args) {
            // 1. 初始化
            String s0 = "abc";
            String s1 = new String("abd");

            // 2. 计算长度
            String strLen1 = "abc";
            String strLen2 = "Java语言";
            System.out.println("strLen1长度: " + strLen1.length()); // 3
            System.out.println("strLen2长度: " + strLen2.length()); // 6

            // 3. 字符串比较
            String s = new String("Java");
            String m = "java";
            System.out.println("用equals()比较，java和Java结果为" + s.equals(m));             // false
            System.out.println("用equalsIgnoreCase()比较，java和Java结果为" + s.equalsIgnoreCase(m)); // true

            String sAddr1 = "abc";
            String sAddr2 = new String("abc");
            System.out.println("使用==比较地址: " + (sAddr1 == sAddr2)); // false

            // 4. 字符串连接
            String conn1 = "World" + "!";      // +号连接
            String conn2 = s0.concat(conn1);   // concat()方法连接
            System.out.println("连接结果: " + conn2); // abcWorld!

            // 5. 获取指定字符
            String charStr = "abc";
            char c = charStr.charAt(1);
            System.out.println("索引1处的字符: " + c); // b

            // 6. 字符串提取方法验证
            String extractStr = "abcdefabc";
            System.out.println("字符a第一次出现的位置为" + extractStr.indexOf('a'));           // 0
            System.out.println("字符串bc第一次出现的位置为" + extractStr.indexOf("bc"));        // 1
            System.out.println("字符a最后一次出现的位置为" + extractStr.lastIndexOf('a'));      // 6
            System.out.println("从位置3开始到结束的字符串" + extractStr.substring(3));          // defabc
            System.out.println("从位置3开始到6之间的字符串" + extractStr.substring(3, 6));      // def
        }
    }

