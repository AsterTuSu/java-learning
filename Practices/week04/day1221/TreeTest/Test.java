package week04.day1221.TreeTest;

import java.util.Comparator;
import java.util.TreeSet;

public class Test {
    public static void main(String[] args) {
        TreeSet<Student> students=new TreeSet<>(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                int i=o2.getTotalScore()-o1.getTotalScore();
                if (i==0){
                    return o1.getName().compareTo(o2.getName());
                }
                return i;
            }
        });
        students.add(new Student("张三",20));
        students.add(new Student("李四",22));
        students.add(new Student("王五",23));
        students.add(new Student("李八",20));
        students.add(new Student("张三", 20));

        for (Student student : students) {
            System.out.println(student);
        }


    }
}
