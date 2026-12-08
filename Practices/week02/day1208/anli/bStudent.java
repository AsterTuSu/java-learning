package week02.day1208.anli;

public class bStudent extends Student{

    public bStudent() {
    }

    public bStudent(String name, int age, String grade) {
        super(name, age, grade);
    }

    @Override
    public void study(){
        System.out.println("研究生学生正在攻读硕士学位");
    }

    @Override
    public void sleep() {
        System.out.println("研究生宿舍升级去豪华宿舍睡觉");
    }
}
