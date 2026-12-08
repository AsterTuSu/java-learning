package week02.day1208.anli;

public class aStudent extends Student{
    public aStudent() {
    }

    public aStudent(String name, int age, String grade) {
        super(name, age, grade);
    }

    @Override
    public void study(){
        System.out.println("本科学生正在攻读学士学位");
    }
}
