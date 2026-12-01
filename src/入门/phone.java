package 入门;

public class phone {
    String brand;
    double price;
    static String name;
    public void playgame() {
        System.out.println("手机正在打游戏");
    }

    private int age;
    public int setAge(int age){
        if (age>=18 && age<=50){
            this.age=age;
        }
        else {System.out.println("数据不合法");}
        return age;
    }



}
