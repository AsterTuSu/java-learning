package week03.day1214;

import java.util.Scanner;

public class ExceptionPractice {
    public static void main(String[] args) {
//        Scanner scanner=new Scanner(System.in);
//        System.out.println("请输入你的分数");
//        int score=scanner.nextInt();


        int[] scores = {-1, 60, 101};

        for (int i = 0; i < scores.length; i++) {
            int score = scores[i];
            try {
                validateScore(score);
                System.out.println("成绩校验通过");
            } catch (IllegalArgumentException e) {
                System.out.println("成绩无效：" + e.getMessage());
            } finally {
                System.out.println("本次校验结束");
            }
        }
    }
    public static void validateScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("成绩必须在0到100之间");
        }
    }
}
