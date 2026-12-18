package week03.day1218;

import java.util.ArrayList;
import java.util.Collection;

public class forTest {
    public static void main(String[] args) {
        //创建集合并添加元素
        Collection<String> a=new ArrayList<>();
        a.add("a");
        a.add("b");
        a.add("c");
        //利用增强for循环遍历集合
        for(String s:a){
            System.out.println(s);
        }
    }
}
