package week03.day1217.Student;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Test {
    public static void main(String[] args) {
        //创建HashMap集合，键是学生对象，值是籍贯
        HashMap<Student,String> list=new HashMap<>();

        list.put(new Student("张三",18),"北京");
        list.put(new Student("李四",19),"上海");
        list.put(new Student("王五",20),"深圳");


        Set<Student> students = list.keySet();
        for (Student s : students) {
            String address = list.get(s);
            System.out.println(s+" "+address);

        }

        System.out.println("-------------------");


        Set<Map.Entry<Student, String>> entries = list.entrySet();
        for (Map.Entry<Student, String> entry : entries) {
            Student key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key+" "+value);
        }
    }
}
