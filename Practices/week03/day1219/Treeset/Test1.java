package week03.day1219.Treeset;

import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Test1 {
    public static void main(String[] args) {
       TreeSet<Student> st=new TreeSet<>();

        Student s1=new Student("张三",20);
        Student s2=new Student("李四",22);
        Student s3=new Student("王五",23);
//        Student s4=new Student("张三",20);
        st.add(s1);
        st.add(s3);
        st.add(s2);
//        st.add(s4);

        System.out.println(st);
        //底层是红黑树
    }
}
