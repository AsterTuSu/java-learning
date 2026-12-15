package week03.day1215.gfTest;

import java.util.Scanner;

public class Test {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        GirlFriend gf=new GirlFriend();
        while (true) {
            try {
                System.out.println("请输入你的姓名");
                String name=scanner.nextLine();
                gf.setName(name);
                System.out.println("请输入你的年龄");
                String ageStr=scanner.nextLine();
                int age=Integer.parseInt(ageStr);
                gf.setAge(age);
                break;
            } catch (NumberFormatException e) {
                System.out.println("输入的年龄格式不正确");
                continue;
            }catch (RuntimeException e){
                System.out.println("输入的姓名或者年龄的范围不正确");
                continue;
            }
        }

        System.out.println("你的姓名是："+gf.getName()+"，你的年龄是："+gf.getAge());
    }
}
