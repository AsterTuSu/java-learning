package week03.day1217;

import java.util.HashMap;
import java.util.Map;

public class Test {
    public static void main(String[] args){
        //声明一个Map集合，键是String类型，值是String类型
        Map<String, String> map=new HashMap<>();

        //添加元素，如果键不存在，就添加进map中，返回null
        //如果键存在，就会覆盖值，返回被替换的值
        map.put("张三","是一名学生");
        map.put("李四","是一名男生");
        map.put("王五","是一名人类");
//        String m = map.put("张三", "是一名老师");
//        System.out.println(m);
//        System.out.println(map);

        //删除元素，返回被删除的值
//        String m1 = map.remove("张三");
//        System.out.println(m1);
//        System.out.println(map);

        //清空所有键值对元素，没有返回值
//        map.clear();

        //判断键是否存在，返回boolean类型
        //如果键存在，返回true，否则返回false
//        boolean a = map.containsKey("张三");
//        System.out.println(map);
//        System.out.println(a);

        //判断值是否存在，返回boolean类型
        //如果值存在，返回true，否则返回false
//        boolean b = map.containsValue("是一名学生");
//        System.out.println(map);
//        System.out.println(b);


        //判断map是否为空，返回boolean类型
        //如果map为空，返回true，否则返回false
        boolean c = map.isEmpty();
//        System.out.println(c);

        //获取map的长度，返回int类型
        map.size();
        System.out.println(map.size());


    }
}
