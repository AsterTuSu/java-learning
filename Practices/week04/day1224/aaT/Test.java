package week04.day1224.aaT;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
        //创建集合
        ArrayList<String> list=new ArrayList<>();
        Collections.addAll(list,"张无忌,29","周芷若,28","赵敏,24","张强,25","张三丰,26");

        //把集合中的数据封装成Student对象并添加到List集合中
        list.stream().map(new Function<String, Student>() {
            @Override
            public Student apply(String s) {
                String[] arr=s.split(",");
                String name=arr[0];
                int age=Integer.parseInt(arr[1]);

                return new Student(name,age);
            }
        }).forEach(s->System.out.println(s));

        System.out.println("-----------------------------");


        //使用引用方法
        List<Student> aaa = list.stream().map(Student::new).collect(Collectors.toList());
        System.out.println(aaa);
    }
}
