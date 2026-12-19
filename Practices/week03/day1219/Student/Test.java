package week03.day1219.Student;

import java.util.HashSet;
import java.util.Set;

public class Test {
    public static void main(String[] args) {
        Set<Student> set=new HashSet<>();

        Student s1=new Student("张三",20);
        Student s2=new Student("李四",20);
        Student s3=new Student("王五",20);
        Student s4=new Student("张三",20);
        set.add(s1);
        set.add(s2);
        set.add(s3);
        set.add(s4);

        for (Student ss : set) {
            System.out.println(ss);
        }

    }
}
