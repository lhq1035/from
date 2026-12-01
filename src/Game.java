import java.util.Random;
import java.util.Scanner;

public class Game {
    private int num;
    public Game() {
        Random rand = new Random();
        num = rand.nextInt(100) + 1;
    }
    public void play() {
        int cishu = 5;
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个1-100之间的整数");
        for (int i = 0; i < cishu; i++) {
            int guess = sc.nextInt();
            if (guess == 0) {
                System.out.println("放弃游戏");
                break;
            }
            if (guess > num) {
                System.out.println("猜大了");
            } else if (guess < num) {
                System.out.println("猜小了");
            } else {
                System.out.println("猜对了");
                System.out.println("You Win");
                break;
            }
            if (i==cishu-1 && guess !=num){
                System.out.println("Game Over");
            }
        }
    }
}
