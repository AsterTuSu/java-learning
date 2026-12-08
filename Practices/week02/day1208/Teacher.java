package week02.day1208;

public class Teacher extends Person{
    String subject;

    public Teacher() {
        System.out.println("子类Teacher的空参构造执行了");

    }

    public Teacher(String name, int age,String subject) {
        super(name, age);
        this.subject = subject;
        System.out.println("子类Teacher的有参构造执行了");
    }
}
