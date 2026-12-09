package week02.day1209.s1;

public class Test {
    public static void main(String[] args) {
        Person[] p={
                new Student("张三","zhangsan","123456"),
                new Teacher("李四","lisi","123456"),
                new Admin("王五","wangwu","123456")
        };

        StudentManager ssm=new StudentManager();
        for(int i=0;i<p.length;i++){
            ssm.register(p[i]);
        }
        System.out.println("------------------------");

        Student s=new Student("张三","zhangsan","123456");
        StudentManager sm=new StudentManager();
        sm.register(s);
        System.out.println("------------------------");
        Teacher t=new Teacher("李四","lisi","123456");
        StudentManager tm=new StudentManager();
        tm.register(t);
        System.out.println("------------------------");
        Admin a=new Admin("王五","wangwu","123456");
        StudentManager am=new StudentManager();
        am.register(a);
    }
}
