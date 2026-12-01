package 练习1;

import java.util.Arrays;

public class 拼接数组 {
    public static void main(String[] args) {
        int []arr={1,2,3,78,345,23,1};
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i!=arr.length-1){
                System.out.print(",");
            }
            else {
                System.out.println("]");
            }
        }
        String b = a(arr);
        System.out.println(b);
    }
    public static String a(int[] arr){
        if(arr==null){
            return "";
        }
        if (arr.length==0){
            return "[]";
        }
        String result="[";
        for (int i = 0; i < arr.length; i++) {
            result+=arr[i];
            if (i!= arr.length-1){
                result+=",";
            }
            else {
                result+="]";
            }
        }
        return result;
    }
}
