package week01.day1202.MainTest;

public class Student {
    private String name;
    private int score;


    public Student(){

    }

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public void setName(String name){
        this.name = name;

    }

    public String getName(){
        return name;
    }

    public void setScore(int score){
        this.score = score;

    }

    public int getScore(){
        return score;
    }

    public void showInfo(){
        System.out.println("学生姓名"+name+" "+"学生成绩为"+score);
    }

    public boolean isPass(){
        if(score >= 60){
            return true;
        }
        return false;
    }
}
