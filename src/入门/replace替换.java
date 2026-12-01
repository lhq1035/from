package 入门;

public class replace替换 {
    public static void main(String[] args) {
        String talk ="你玩得真好,下次别玩了.tmd,sb";
        String arr[]={"cnm","tmd","sb","mlgb"};
        for (int i = 0; i < arr.length; i++) {
            talk=talk.replace(arr[i],"***");
        }
        System.out.println(talk);
    }
}
