package week02.day1207;

public class Teacher extends Person{
    String subject;

    public void teach(){
        System.out.println(name+"正在讲授"+subject);
    }

}
