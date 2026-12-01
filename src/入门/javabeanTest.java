package 入门;

public class javabeanTest {
    public static void main(String[] args) {
        javabean j=new javabean("lhq","123456a","123@qq.com","男",24);
        System.out.println("用户名为:"+j.getUsername());
        System.out.println("密码为:"+j.getPassword());
        System.out.println("邮箱为:"+j.getEmail());
        System.out.println("性别为:"+j.getGender());
        System.out.println("年龄是:"+j.getAge());
    }
}
