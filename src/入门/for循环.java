package 入门;
import java.util.Scanner;
public class for循环 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num1= sc.nextInt();
        int num2= sc.nextInt();
        int sum=0;
        for(int i=num1;i<=num2;i++){
            if (i%3==0 & i%5==0){
                sum+=1;
            }
        }
        System.out.println(sum);
    }
}
