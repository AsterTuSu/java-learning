package week01.day1201;

import java.util.Random;

public class Test2 {
    //编写一个程序让它可以随机打乱数组
    public static void main(String[] args){
        //1.先定义一个静态数组
        int[] arr={1,2,3,4,5,6,7,8,9};
        //如何打乱数组
        //遍历数组使其两两交换
        int temp;
        Random random=new Random();
        for (int i = 0; i < arr.length; i++) {
            int randomTest=random.nextInt(arr.length);
            temp=arr[i];
            arr[i]=arr[randomTest];
            arr[randomTest]=temp;

        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
    }
}
