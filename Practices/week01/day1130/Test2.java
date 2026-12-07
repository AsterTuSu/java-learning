package week01.day1130;

import java.util.Scanner;

public class Test2 {
    //使用方法编写一个累加的程序
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("请输入一个大于0整数");
            int num = scanner.nextInt();
            if (!numisRight(num)){
                continue;
            }
            int sum = sumTo(num);
            System.out.println("1到" + num + "的累加和是" + sum);
            break;
        }


        scanner.close();

    }
    public  static int sumTo(int num){
        int sum = 0;
        for (int i = 1; i <= num; i++) {
            sum += i;
        }
        return sum;
    }
    public static boolean numisRight(int num){
        if (num <=0 ){
            System.out.println("请输入正确的数字");
            return false;
        }
        return true;
    }
}
