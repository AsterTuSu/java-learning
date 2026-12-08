package week02.day1208.anli;

public class Test {
    public static void main(String[] args) {
        aStudent s1 = new aStudent("张三", 20, "本科");
        System.out.println(s1.getName()+" "+s1.getAge()+" "+s1.getGrade());
        s1.study();
        s1.eat();
        s1.sleep();
        System.out.println("-------------------");
        bStudent s2 = new bStudent("李四",18,"研究生");
        System.out.println(s2.getName()+" "+s2.getAge()+" "+s2.getGrade());
        s2.study();
        s2.eat();
        s2.sleep();
        System.out.println("-------------------");
        aTeacher t1=new aTeacher("王五",30,"专业课");
        System.out.println(t1.getName()+" "+t1.getAge()+" "+t1.getSubject());
        t1.teach();
        t1.eat();
        t1.sleep();
        System.out.println("-------------------");
        bTeacher t2=new bTeacher("赵六",35,"通识课课");
        System.out.println(t2.getName()+" "+t2.getAge()+" "+t2.getSubject());
        t2.teach();
        t2.eat();
        t2.sleep();
    }
}
