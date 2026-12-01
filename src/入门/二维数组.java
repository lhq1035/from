package 入门;

public class 二维数组 {
    public static void main(String[] args) {
        int[][] arr = new int[][]{{22, 66, 44}, {77, 33, 88}, {25, 45, 65}, {11, 66, 99}};
        int year = 0;
        for (int i = 0; i < arr.length; i++) {
            int quarter = 0;
            for (int j = 0; j < 3; j++) {
                quarter += arr[i][j];
                year += arr[i][j];
            }
            System.out.println("第" + (i + 1) + "季度的营业额为" + quarter);
        }
        System.out.println("全年营业额为:" + year);
    }
}


