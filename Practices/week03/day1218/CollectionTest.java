package week03.day1218;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CollectionTest {
    public static void main(String[] args) {
        //创建一个集合并添加元素
        List<String> a=new ArrayList<>();
        a.add("a");
        a.add("b");
        a.add("c");
        //获取迭代器对象
        Iterator<String> it = a.iterator();
        //利用循环遍历
        while(it.hasNext()){
            String s=it.next();
            System.out.println(s);
        }
    }
}
