package week01.day1201;

import java.util.Random;

public class Test3 {
    //编写一个程序随机存入10个1-100的数字到数组里，不可以有重复的数字
    public static void main(String[] args){
        //定义一个动态数组
        int[] arr=new int[10];
        //定义一个随机数
        Random r=new Random();

        //遍历数组
        for (int i = 0; i < arr.length; ) {
            int num=r.nextInt(100)+1;
            //对随机数进行判断在数组内是否有重复的
            int count=0;
            for(int j=0;j<arr.length;j++){
                if (num==arr[j]){
                    count++;
                    //如果有重复的就跳出循环
                    break;
                }
            }

            if (count==0){
                arr[i]=num;
                //只有满足不重复的要求才会自增
                i++;
            }

        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }

}
