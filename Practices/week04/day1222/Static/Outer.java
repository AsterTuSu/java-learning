package week04.day1222.Static;

public class Outer {
    int a=10;
    static int b=20;


    static class Inner{
        Outer aaa=new Outer();
        public void show(){
            System.out.println(aaa.a);
            System.out.println(b);
            System.out.println("非静态方法被调用了");
        }

        public static void show2(){
            Outer aaa=new Outer();
            System.out.println(aaa.a);
            System.out.println(b);
            System.out.println("静态方法被调用了");
        }

    }
}
