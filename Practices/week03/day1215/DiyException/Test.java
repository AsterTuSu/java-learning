package week03.day1215.DiyException;



import week03.day1215.DiyException.GirlFriend;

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
                e.printStackTrace();
                continue;
            }catch (AgeoutException e){
                e.printStackTrace();
                continue;
            }catch (NameoutException e){
                e.printStackTrace();
                continue;
            }
        }

        System.out.println("你的姓名是："+gf.getName()+"，你的年龄是："+gf.getAge());
    }
}
