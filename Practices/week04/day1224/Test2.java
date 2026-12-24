package week04.day1224;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Predicate;

public class Test2 {
    public static void main(String[] args) {
        //新建集合添加数据
        ArrayList<String> list=new ArrayList<>();
        Collections.addAll(list,"张无忌","周芷若","赵敏","张强","张三丰");

        //过滤开头姓张的
        list.stream().filter(s->s.startsWith("张")).filter(s->s.length()==3).forEach(s->System.out.println(s));

        list.stream().filter(new Predicate<String>() {
            @Override
            public boolean test(String s) {
                return s.startsWith("张")&&s.length()==3;
            }
        }).forEach(s->System.out.println(s));

        //新建一个成员方法引用
        StringOOO ooo= new StringOOO();
        list.stream().filter(ooo::useTest).forEach(s->System.out.println(s));

    }
}
