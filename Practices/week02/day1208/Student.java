package week02.day1208;

public class Student extends Person{
    String grade;

    public Student() {
        System.out.println("子类的空参构造执行了");
    }

    public Student(String name, int age,String grade) {
        //父类中的属性通过super关键字传递给父类进行赋值
        super(name, age);
        this.grade = grade;
        System.out.println("子类Student的有参构造执行了");
    }
}
