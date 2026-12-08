package week02.day1208;

public class Test {
    public static void main(String[] args) {
        Student s1=new Student("张三",18,"大一");
        Teacher t1=new Teacher("李四",30,"Java");
        System.out.println(s1.name+" "+s1.age+" "+s1.grade);
        System.out.println(t1.name+" "+t1.age+" "+t1.subject);
    }
}
