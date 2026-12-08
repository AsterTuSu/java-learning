package week02.day1208.anli;

public class aTeacher extends Teacher{
    public aTeacher() {
    }

    public aTeacher(String name, int age, String subject) {
        super(name, age, subject);
    }

    @Override
    public void teach(){
        System.out.println("专业课教师正在上课");
    }
}
