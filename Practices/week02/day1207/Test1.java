package week02.day1207;

public class Test1 {
    public static void main(String[] args){
        Student s1=new Student();
        s1.name="乐乐";
        s1.age=18;
        s1.grade="大一";
        System.out.println(s1.name+" "+s1.age+" "+s1.grade);
        s1.eat();
        s1.study();

        Teacher t1 =new Teacher();
        t1.name="四凤";
        t1.age=30;
        t1.subject="Java";
        System.out.println(t1.name+" "+t1.age+" "+t1.subject);
        t1.eat();
        t1.teach();



    }
}
