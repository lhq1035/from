package 完整的javabean类;

public class pingpang extends athlete implements speek{
    public pingpang() {
    }

    public pingpang(String name, int age) {
        super(name, age);
    }

    @Override
    public void learn() {
        System.out.println("学打乒乓球");
    }
    @Override
    public void speek() {
        System.out.println("说英语");
    }
}
