package week03.day1219.Student;

import java.util.LinkedHashSet;

public class Test1 {
    public static void main(String[] args) {
        LinkedHashSet<Student> lik=new LinkedHashSet<>();

        Student s1=new Student("张三",20);
        Student s2=new Student("李四",20);
        Student s3=new Student("王五",20);
        Student s4=new Student("张三",20);
        lik.add(s1);
        lik.add(s3);
        lik.add(s2);
        lik.add(s4);

        System.out.println(lik);
        System.out.println("================================");

        for (Student ss : lik) {
            System.out.print(ss);
        }
    }
}
