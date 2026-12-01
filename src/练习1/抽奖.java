package 练习1;

import java.util.Random;

public class 抽奖 {
    public static void main(String[] args) {
        Random r = new Random();
        int a[] = {2, 588, 888, 1000, 10000};
        int temp;
        for (int i = 0; i < a.length; i++) {
            int sj= r.nextInt(a.length);
            temp=a[i];
            a[i]=a[sj];
            a[sj]=temp;
        }
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }
    }
}
