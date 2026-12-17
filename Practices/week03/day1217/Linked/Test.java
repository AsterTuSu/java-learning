package week03.day1217.Linked;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Test {
    public static void main(String[] args) {
        LinkedHashMap<String,Integer> lk=new LinkedHashMap<>();
        lk.put("张三",18);
        lk.put("李四",19);
        lk.put("王五",20);
        lk.put("赵六",21);
        lk.put("孙七",22);
        lk.put("周八",23);
        lk.put("吴九",24);
        lk.put("郑十",25);
        lk.put("陈十一",26);
        lk.put("张十二",27);
        lk.put("李十三",28);
        lk.put("王十四",29);
        lk.put("赵十五",30);
        lk.put("孙十六",31);
        lk.put("周十七",32);
        lk.put("吴十八",33);
        lk.put("郑十九",34);
        lk.put("陈二十",35);

        Set<Map.Entry<String, Integer>> entries = lk.entrySet();
        for (Map.Entry<String, Integer> entry : entries) {
            String key=entry.getKey();
            Integer value=entry.getValue();
            System.out.println(key+" "+value);
        }
    }
}
