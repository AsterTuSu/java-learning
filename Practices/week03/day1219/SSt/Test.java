package week03.day1219.SSt;

import java.util.Comparator;
import java.util.TreeSet;

public class Test {
    public static void main(String[] args) {
        TreeSet<Student> st=new TreeSet<>(new Comparator<Student>() {
            // 本练习按姓名去重；生产环境应使用唯一编号
            @Override
            public int compare(Student o1, Student o2) {
                int nameCompare = o1.getName().compareTo(o2.getName());
                if (nameCompare != 0) {
                    int sum = o1.getChinese() + o1.getMath() + o1.getEnglish();
                    int sum2 = o2.getChinese() + o2.getMath() + o2.getEnglish();
                    int i = sum-sum2;
                    i = i == 0 ? o1.getChinese() - o2.getChinese() : i;
                    i = i == 0 ? o1.getMath() - o2.getMath() : i;
                    i = i == 0 ? o1.getEnglish() - o2.getEnglish() : i;
                    i = i == 0 ? o1.getAge() - o2.getAge() : i;
                    i=i==0?nameCompare:i;

                    return i;
                }
                return 0;
            }
        });

        Student s1=new Student("张三",20,90,78,80);
        Student s2=new Student("李四",22,90,78,89);
        Student s3=new Student("王五",23,22,70,88);
        Student s4=new Student("张三",20,68,70,80);
        st.add(s1);
        st.add(s3);
        st.add(s2);
        st.add(s4);
        for (Student student : st) {
            System.out.println(student);
            System.out.println("总分为:"+(student.getChinese()+student.getMath()+student.getEnglish()));

        }
    }
}
