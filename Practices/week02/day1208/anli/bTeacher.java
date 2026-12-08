package week02.day1208.anli;

public class bTeacher extends Teacher {
    public bTeacher() {
    }

    public bTeacher(String name, int age, String subject) {
        super(name, age, subject);
    }

    @Override
    public void teach(){
        System.out.println("通识课教师正在上课");
    }
}
