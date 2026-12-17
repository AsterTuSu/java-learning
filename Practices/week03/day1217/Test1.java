package week03.day1217;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Test1 {
    public static void main(String[] args) {
        //1 .创建map集合的对象
        Map<String, String> map = new HashMap<>();
        map.put("张三","李四");
        map.put("王五","赵六");
        map.put("孙七","周八");


        //获取所有的键放在单列集合中
        Set<String> keys = map.keySet();
        //遍历集合
        for (String key : keys) {
//             System.out.println(key);
            String va = map.get(key);
            System.out.println(key+" "+va);

        }

    }
}
