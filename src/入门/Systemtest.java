package 入门;

public class Systemtest {
    /**
     * 程序的主入口方法
     *
     * @param args 命令行参数数组
     */
    public static void main(String[] args) {

        // 退出程序，状态码为0表示正常退出
        //退出程序，状态码为1表示异常退出
       //System.exit(0);

        long startTime=System.currentTimeMillis(); // 获取当前程序运行开始时间的毫秒数
        int arr1[]={1,2,3,4,5,6,7,8,9,10};
        int arr2[]=new int[10];
        System.arraycopy(arr1,0,arr2,2,7);
        System.out.println("arr2数组元素为：");
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i]+" ");
        }
        System.out.println();
        long endTime=System.currentTimeMillis(); // 获取当前程序运行结束时间的毫秒数
        System.out.println("程序运行时间："+(endTime-startTime)+"毫秒");
    }
}
