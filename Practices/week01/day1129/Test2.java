package week01.day1129;

import java.util.Scanner;

public class Test2 {
    //编写一个程序输入一个数字输出它从1-9的乘法结果
    public static void main(String[] args) {
        //获取一个用户输入的数字
        Scanner scanner = new Scanner(System.in);
       Task1:
        while (true){
            System.out.println("请输入一个整数（1-9）");
            int num =scanner.nextInt();
            if (num < 1 || num > 9){
                System.out.println("请输入正确的数字");
                continue Task1;
            }
            System.out.println("乘法表如下：");
            for (int i = 1; i <= 9; i++) {
                int result =num *i;
                System.out.print(num + "*" + i + "=" + result);
                System.out.print(" ");
            }
            break;
        }

    }
}
