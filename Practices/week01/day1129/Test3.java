package week01.day1129;

import java.util.Scanner;

public class Test3 {
    //编写一个累加到n的程序
    public static void main(String[] args){
        //获取用户输入的数字
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个整数");
        int num = scanner.nextInt();
        //计算累加和
        int sum = 0;
        for (int i = 1; i <= num; i++) {
            sum += i;
        }
        System.out.println("1到" + num + "的累加和是" + sum);
    }
}
