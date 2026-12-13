package week02.day1213;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args){
        //新建一个集合，并限定存储类型
        ArrayList<String> list =new ArrayList<>();//在JDK7以后new后面的<>可以省略数据类型

        list.add("123");
        list.add("456");
        list.add("789");
        list.add(0,"223");
        System.out.println(list);

        String res = list.remove(0);
        System.out.println(res);
        list.remove("123");
        System.out.println(list);


        list.set(0,"663");
        System.out.println(list);

        String s = list.get(0);
        System.out.println(s);

        //size()获取集合中元素的个数
        System.out.println(list.size());

        for (int i = 0; i < list.size(); i++) {
            String a=list.get(i);
            System.out.print(a+" ");
        }
        System.out.println("----------------------");

        int sum=0;
        int max=Integer.parseInt(list.get(0));
        //求集合的最大值和总和
        for (int i = 0; i < list.size(); i++) {
            int a=Integer.parseInt(list.get(i));
            sum+=a;
            if(a>max){
                max=a;
            }

        }
        System.out.println("最大值："+max);
        System.out.println("总和："+sum);
    }
}
