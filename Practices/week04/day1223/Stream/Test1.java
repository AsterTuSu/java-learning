package week04.day1223.Stream;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Test1 {
    public static void main(String[] args) {
        //双列集合无法直接使用stream流需要转换
        HashMap<String,Integer> list=new HashMap<>();
        list.put("a",1);
        list.put("b",2);
        list.put("c",3);
        list.put("d",4);
        list.put("e",5);

        //获取Stream流
        Set<Map.Entry<String, Integer>> s1 = list.entrySet();

        s1.stream().forEach(name-> System.out.println(name));


    }
}
