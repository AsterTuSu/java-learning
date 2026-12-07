package week01.day1128;

import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        //生成求矩形面积和周长的程序
        //1.首先获取矩形的长和宽
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入矩形的长:");
        int length = scanner.nextInt();
        System.out.println("请输入矩形的宽度:");
        int width = scanner.nextInt();
        //2.计算矩形的周长
        int fulllong = (length + width)*2;
        //3.计算矩形的面积
        int area = length * width;
        //4.输出结果
        System.out.println("矩形的周长是" + fulllong );
        System.out.println("矩形的面积是" + area);

    }
}
