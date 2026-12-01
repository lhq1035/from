package 练习1;
import java.util.Random;
import java.util.Scanner;
public class 双色球 {
    public static void main(String[] args) {
        int create[]=createNumber();
        for (int i=0;i<create.length;i++) {
            System.out.print(create[i]+" ");
        }

        System.out.println();

        int input[]=inputNumber();
        for (int i=0;i<input.length;i++) {
            System.out.print(input[i]+" ");
        }

        //兑奖双色球号码,判断几等奖
        int redcount=0;
        int bluecount=0;
        for (int i = 0; i < input.length-1 ; i++) {
            for (int j = 0; j < create.length-1; j++) {
                if (input[i]==create[j]){
                    redcount++;
                    break;
                }
            }
        }
        if (input[input.length-1]==create[create.length-1])bluecount=1;

//        兑奖代码
        if (redcount == 6 && bluecount == 1) {
            System.out.println("恭喜你中【一等奖】！");
        } else if (redcount == 6 && bluecount == 0) {
            System.out.println("恭喜你中【二等奖】！");
        } else if (redcount == 5 && bluecount == 1) {
            System.out.println("恭喜你中【三等奖】！");
        } else if ((redcount == 5 && bluecount == 0) || (redcount == 4 && bluecount == 1)) {
            System.out.println("恭喜你中【四等奖】！");
        } else if ((redcount == 4 && bluecount == 0) || (redcount == 3 && bluecount == 1)) {
            System.out.println("恭喜你中【五等奖】！");
        } else if (bluecount == 1) {
            System.out.println("恭喜你中【六等奖】！");
        } else {
            System.out.println("未中奖，下次加油！");
        }
    }

    //    用户输入双色球号码
    public static int[] inputNumber(){
        int[] arr=new int[7];
        Scanner sc=new Scanner(System.in);
        for (int i = 0; i < arr.length-1;) {
            System.out.println("请输入第"+(i+1)+"个红球号码");
            int redinput= sc.nextInt();
            if (redinput>=1 && redinput<=33){
                boolean flag=Existence(arr,redinput);
                if (!flag){
                    arr[i]=redinput;
                    i++;
                }
                else {
                    System.out.println("输入的号码重复请重新输入");
                }
            }
            else {
                System.out.println("输入的号码超出范围");
            }
        }
        System.out.println("请输入蓝球号码");
        while (true) {
            int blueinput= sc.nextInt();
            if (blueinput>=1 && blueinput<=16){
                arr[arr.length-1]=blueinput;
                break;
            }
            else {
                System.out.println("输入的号码超出范围请重新输入");
            }
        }
        return arr;
    }
    //    随机生成的双色球号码
    public static int[] createNumber() {
        int a[] = new int[7];
        Random r = new Random();
        for (int i = 0; i < 6;) {
            int redNumber = r.nextInt(33) + 1;
            boolean flag = Existence(a, redNumber);
            if (!flag) {
                a[i] = redNumber;
                i++;
            }
        }
        a[a.length-1] = r.nextInt(16) + 1;
        return a;
    }
    //    判断双色球数组里面是否重复
    public static boolean Existence(int arr[],int number){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==number){
                return true;
            }
        }
        return false;
    }
}

