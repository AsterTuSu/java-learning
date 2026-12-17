package week03.day1217;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Test2 {
    public static void main(String[] args) {
        Map<String,String> map=new HashMap<>();
        map.put("张三","李四");
        map.put("王五","赵六");
        map.put("孙七","周八");

        //通过一个方法获取所有键值对的键值对对象，返回一个set集合
        Set<Map.Entry<String, String>> m = map.entrySet();
        //进行遍历
        for (Map.Entry<String, String> stringStringEntry : m) {
            String key = stringStringEntry.getKey();
            String value = stringStringEntry.getValue();

            System.out.println(key+" "+value);

        }
    }
}
