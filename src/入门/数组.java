package 入门;

import java.util.Random;
import java.util.Scanner;

public class 数组 {
    public static void main(String[] args) {
//    int []array={1,2,3,4,5,6,7,8,9,10};
//        int sum=0;
//        for (int i = 0; i < array.length; i++) {
//             if (array[i]%2==0){
//                 array[i]=array[i]/2;
//             }
//             else {
//                 array[i]=array[i]*2;
//             }
//        }
//        for (int i = 0; i < array.length; i++) {
//            System.out.println(array[i]);
//        }
//        求数组的最大值
//        int arr[]={33,5,22,44,55};
//        int max=arr[0];
//        for (int i = 1; i < arr.length; i++) {
//            if (max<arr[i]){
//                max=arr[i];
//            }
//        }
//        System.out.println(max);

//        int arr1[]=new int[数字]动态规划
//        Random r=new Random();
//        int arr1[]=new int[10];
//        int sum=0,pj=0;
//        for (int i = 0; i <10 ; i++) {
//            arr1[i]=r.nextInt(1,100);
//            sum+=arr1[i];
//            System.out.print(arr1[i]+" ");
//        }
//        pj=sum/10;
//        System.out.println("所有数据的和为:"+sum);
//        System.out.println("所有数据的平均值为:"+pj);
//        for (int i = 0; i <10 ; i++) {
//            if(pj>arr1[i]){
//                System.out.println(arr1[i]);
//            }
//        }

//        int arr2[]={1,2,3,4,5};
//        int temp= arr2.length;
//        arr2[arr2.length-1]=arr2[0];
//        arr2[0]=temp;
//        for (int i = 0; i < arr2.length; i++) {
//            System.out.println(arr2[i]);
//        }
        int arr3[] = {1, 2, 3, 4, 5};
        int temp = 0;
//        方法1
//        for (int i = 0; i < arr3.length ; i++) {
//            for (int j = arr3.length-i-1; j >=i ; j--) {
//
//                temp=arr3[i];
//                arr3[i] = arr3[j];
//                arr3[j] = temp;
//                break;
//
//            }
//        }
//        方法2
//        for (int i=0,j = arr3.length-1; i<j; i++,j--) {
//            temp=arr3[i];
//            arr3[i] = arr3[j];
//            arr3[j] = temp;
//        }
//        for (int i = 0; i < arr3.length; i++) {
//            System.out.println(arr3[i]);
//        }

//        数字加密每位数都加5并且取余10
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int t=num;
        int cs=0;
        while (num!=0){
            num=num/10;
            cs++;
//          cs判断数组的索引大小
        }
        int a[] = new int[cs];
        for (int i = a.length-1; i>=0 ; i--) {
            a[i]=t%10;
            a[i] = (a[i] + 5) % 10;
            t=t/10;
        }
        for (int i = 0, j = a.length - 1; i < j; i++, j--) {
            temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
        int number=0;
        for (int i = 0; i < a.length; i++) {
            number=number*10+a[i];
        }
        System.out.println(number);

//        解密上面的加密数据
        int b[]=new int[a.length];
        for (int i = 0, j = a.length - 1; j>=0; i++, j--) {
            b[i] = a[j];
        }
        for (int i = 0; i < a.length; i++) {
            if (b[i]>=0 && b[i]<=4){
                b[i]=b[i]+10;
            }
            System.out.print(b[i]-5+" ");
        }
    }
}


