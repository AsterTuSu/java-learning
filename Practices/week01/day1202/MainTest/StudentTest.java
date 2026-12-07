package week01.day1202.MainTest;

public class StudentTest {
    public static void main(String[] args) {
//        Student s1=new Student("张三",99);
//        Student s2 = new Student("李四",60);
//        Student s3=new Student("王五",59);
//        s1.showInfo();
//        s2.showInfo();
//        s3.showInfo();
//        System.out.println("张三是否通过"+s1.isPass());
//        System.out.println("李四是否通过"+s2.isPass());
//        System.out.println("王五是否通过"+s3.isPass());
        //现在对原有代码进行修改
        Student[] students={
                new Student("张三",99),
                new Student("李四",60),
                new Student("王五",59)
        };
        int sum=0;
        int max=students[0].getScore();
        int count=0;
        double avg=0.0;
        for (int i=0;i<students.length;i++){
            sum+=students[i].getScore();
            if(students[i].getScore()>max){
                max=students[i].getScore();
            }
            if (students[i].isPass()){
                count++;
            }



        }

        avg=(double) sum/students.length;

        System.out.println("总分数为"+sum);
        System.out.println("最高分为"+max);
        System.out.println("平均分为"+avg);
        System.out.println("通过人数为"+count);


    }
}
