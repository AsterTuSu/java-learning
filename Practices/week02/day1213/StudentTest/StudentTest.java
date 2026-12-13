package week02.day1213.StudentTest;

import java.util.ArrayList;

public class StudentTest {
    public static void main(String[] args){
        ArrayList<Student> students= new ArrayList<>();
        Student s1=new Student(1,"张三",18);
        Student s2=new Student(2,"李四",19);
        Student s3=new Student(3,"王五",20);
        students.add(s1);
        students.add(s2);
        students.add(s3);



        for (int i = 0; i < students.size(); i++) {
            Student x = students.get(i);
            System.out.println(x.getId()+" "+x.getName()+" "+x.getAge());

        }

        int result = findStudent(4, students);
        System.out.println(result);
    }

    public static int findStudent(int id,ArrayList<Student> list){
        for (int i = 0; i < list.size(); i++) {
            Student x = list.get(i);
            if (x.getId()==id){
                return i;
            }
        }
        return -1;
    }
}
