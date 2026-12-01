package 完整的javabean类;

public class test {
    public static void main(String[] args) {
        pingpang pingpang =new pingpang("张三", 18);
        System.out.print(pingpang.getName()+ pingpang.getAge());
        pingpang.speek();
        pingpang.learn();

        lanqiu lanqiu =new lanqiu();
        lanqiu.setName("李四");
        lanqiu.setAge(18);
        System.out.print(lanqiu.getName()+ lanqiu.getAge());
        lanqiu.learn();
    }
}
