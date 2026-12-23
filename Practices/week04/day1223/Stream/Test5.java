package week04.day1223.Stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test5 {
    public static void main(String[] args) {
        ArrayList<String> list=new ArrayList<>();
        list.add("张无忌-男-18");
        list.add("周芷若-女-18");
        list.add("赵敏-女-12");
        list.add("张三丰-男-19");
        list.add("张翠山-男-22");

        //收集所有男性到List集合中
        List<String> newList1 = list.stream().filter(s -> "男".equals(s.split("-")[1])).collect(Collectors.toList());
        System.out.println(newList1);
        //收集所有男性到Set集合中（可以去重）
        Set<String> newList2 = list.stream().filter(s -> "男".equals(s.split("-")[1])).collect(Collectors.toSet());
        System.out.println(newList2);


        //收集所有男性到Map集合中，姓名为键，年龄为值
        Map<String, Integer> newMap1 = list.stream().filter(s -> "男".equals(s.split("-")[1])).collect(Collectors.toMap(new Function<String, String>() {
                                                                                                                            @Override
                                                                                                                            public String apply(String s) {
                                                                                                                                return s.split("-")[0];
                                                                                                                            }
                                                                                                                        },

                new Function<String, Integer>() {
                    @Override
                    public Integer apply(String s) {
                        return Integer.parseInt(s.split("-")[2]);
                    }
                }));

        //使用Lambda表达式优化
        Map<String, Integer> newMap2 = list.stream().filter(s -> "男".equals(s.split("-")[1])).collect(Collectors.toMap(s -> s.split("-")[0], s -> Integer.parseInt(s.split("-")[2])));
        System.out.println(newMap1);
        System.out.println(newMap2);

    }
}
