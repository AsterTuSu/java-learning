package week01.day1128;

import java.util.Scanner;

public class Test4 {
    public static void main(String[] args) {
        //输入三门课程的成绩求他们的总分和平均分，并判断他们的平均分是否大于等于60分
        //1.获取三门课程的成绩
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入第一门课程的成绩");
        double first = scanner.nextDouble();
        System.out.println("请输入第二门课的成绩");
        double second = scanner.nextDouble();
        System.out.println("请输入第三门课的成绩");
        double third = scanner.nextDouble();

        //2.计算平均分
        float avg = (float) (first + second + third) / 3;
        System.out.println("平均分是" + avg);

        //3.计算总分
        double sum = first + second + third;
        System.out.println("总分是" + sum);

        //4.判断平均分是否大于等于60分
        if (avg >= 60 && avg <+100){
            System.out.println("你的分数合格了");
        }else if (avg<60 && avg>=0){
            System.out.println("你的分数不合格");
        }else {
            System.out.println("请输入正确的分数");
        }

    }
}
