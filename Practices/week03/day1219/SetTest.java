package week03.day1219;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetTest {
    public static void main(String[] args) {
        Set<String> set=new HashSet<>();
        set.add("a");
        set.add("b");
        set.add("c");
        set.add("d");
        set.add("e");
        set.add("f");
        set.add("g");
        //迭代器遍历
        Iterator<String> it = set.iterator();
        while(it.hasNext()){
            String a = it.next();
            System.out.println(a);
        }
        System.out.println("=====================");

        //增强for循环
        for (String s : set) {
            System.out.println(s);

        }


    }
}
