package week01.day1130;

import java.util.Scanner;

public class Test1 {
    //对昨天的成绩判断程序使用方法进行重构

    //    Scanner scanner = new Scanner(System.in);
//
//        while (true) {
//        System.out.println("请输入你的考试成绩");
//        int score = scanner.nextInt();
//
//        //对输入的成绩进行判断
//        if (score < 0 || score > 100) {
//            System.out.println("请输入正确的成绩");
//            continue ;
//        }
//
//        //进行分级90、80、70、60、50、0
//        if (score >= 90 && score <= 100) {
//            System.out.println("你的成绩是A");
//        } else if (score >= 80 && score < 90) {
//            System.out.println("你的成绩是B");
//        } else if (score >= 70 && score < 80) {
//            System.out.println("你的成绩是C");
//        } else if (score >= 60 && score < 70) {
//            System.out.println("你的成绩是D");
//        } else {
//            System.out.println("你的成绩不合格");
//        }
//
//        break;
//    }
//
//        scanner.close();
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        while (true) {
            System.out.println("请输入你的成绩");
            int score = scanner.nextInt();

            if (!isValidScore(score)) {
                continue;
            }



            System.out.println("你的成绩是" + getGrade(score));
            break;


        }
        scanner.close();
    }


    public static boolean isValidScore(int point){
        if (point < 0 || point > 100) {
            System.out.println("请输入正确的成绩");
            return false;
        }
        return true;

    }

    public static String getGrade(int score){
        if(score >= 90 && score <= 100)return "A";
        if(score >= 80 && score < 90)return "B";
        if(score >= 70 && score < 80)return "C";
        if(score >= 60 && score < 70)return "D";
        else return "不合格";


    }
}
