package 入门;

public class 对象 {
    public static void main(String[] args) {
        phone p=new phone();
        p.brand="小米";
        p.price=3999;
        System.out.println(p.brand);
        System.out.println(p.price);
        p.playgame();

        phone age=new phone();
        int result=age.setAge(19);
        System.out.println(result);
    }

}
