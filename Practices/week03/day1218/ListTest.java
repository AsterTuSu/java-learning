package week03.day1218;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListTest {
    public static void main(String[] args) {
        //新建一个集合
        List<String> a=new ArrayList<>();

        //添加元素
        a.add("a");
        a.add("b");
        a.add("c");
        //迭代器
        Iterator<String> it=a.iterator();
        while(it.hasNext()){
            String s=it.next();
            System.out.println(s);
        }
        System.out.println("-----------------");

        //增强for
        for (String s : a) {
            System.out.println(s);

        }
        System.out.println("-----------------");
        //普通for循环遍历
        for (int i = 0; i < a.size(); i++) {
            System.out.println(a.get(i));

        }
        System.out.println("-----------------");
        //列表迭代器
        ListIterator<String> lit = a.listIterator();
        while(lit.hasNext()){
            String s=lit.next();
            System.out.println(s);
        }


        System.out.println("包含b：" + a.contains("b"));
        System.out.println("删除b：" + a.remove("b"));
        System.out.println("当前数量：" + a.size());
        System.out.println("是否为空：" + a.isEmpty());
    }
}
