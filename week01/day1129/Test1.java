package day1129;

import java.util.Scanner;

public class Test1 {
    //编写一个成绩分级的程序
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Task1:
        while (true) {
            System.out.println("请输入你的考试成绩");
            int score = scanner.nextInt();

            //对输入的成绩进行判断
            if (score < 0 || score > 100) {
                System.out.println("请输入正确的成绩");
                continue Task1;
            }

            //进行分级90、80、70、60、50、0
            if (score >= 90 && score <= 100) {
                System.out.println("你的成绩是A");
            } else if (score >= 80 && score < 90) {
                System.out.println("你的成绩是B");
            } else if (score >= 70 && score < 80) {
                System.out.println("你的成绩是C");
            } else if (score >= 60 && score < 70) {
                System.out.println("你的成绩是D");
            } else {
                System.out.println("你的成绩不合格");
            }

            break;
        }

        scanner.close();
    }
}
