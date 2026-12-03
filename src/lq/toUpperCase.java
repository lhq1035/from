package lq;

import java.util.Scanner;

public class toUpperCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        char[] dz = str.toCharArray();

        for (int i = 0; i < dz.length; i++) {
            if (dz[i]=='a'||dz[i]=='e'||dz[i]=='i'||dz[i]=='o'||dz[i]=='u') {
                dz[i]=Character.toUpperCase(dz[i]);
            }
            System.out.println(dz[i]);
        }
    }

}
