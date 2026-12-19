package week03.day1219.Hashset;

public class Test1 {
    public static void main(String[] args) {
        Student s1=new Student("张三",23);
        Student s2=new Student("张三",23);
        Student s3=new Student("王五",25);
        Student s4=new Student("赵六",26);
        Student s5=new Student("田七",27);

        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(s3.hashCode());
        System.out.println(s4.hashCode());
        System.out.println(s5.hashCode());
    }



}
