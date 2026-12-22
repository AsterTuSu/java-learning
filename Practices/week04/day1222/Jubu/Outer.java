package week04.day1222.Jubu;

public class Outer {

    public void show(){
        int a=10;

        class Inner{

            public void show1(){
                System.out.println(a);
                System.out.println("局部内部类的方法");

            }

            public static void show2(){
                System.out.println("局部内部类的静态方法");
            }
        }
        Inner inn=new Inner();
        inn.show1();
        Inner.show2();
    }
}
