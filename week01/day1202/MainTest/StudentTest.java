package day1202.MainTest;

public class StudentTest {
    public static void main(String[] args) {
        Student s1=new Student("张三",99);
        Student s2 = new Student("李四",60);
        Student s3=new Student("王五",59);
        s1.showInfo();
        s2.showInfo();
        s3.showInfo();
        System.out.println("张三是否通过"+s1.isPass());
        System.out.println("李四是否通过"+s2.isPass());
        System.out.println("王五是否通过"+s3.isPass());

    }
}
