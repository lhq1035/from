package 入门;

public class 调用test {
    public static void main(String[] args) {
        Enum t1=Enum.PAYMENT_PENDING;
        System.out.println(t1.getName());
        Enum t2=Enum.DELIVERED;
        System.out.println(t2.getName());
        System.out.println(Enum.values());
    }
}
