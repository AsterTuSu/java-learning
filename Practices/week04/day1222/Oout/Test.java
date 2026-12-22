package week04.day1222.Oout;

public class Test {
    public static void main(String[] args) {
//        Out.Inner inner=new Out().new Inner();

        Out i=new Out();
        Object o= i.getInn();
        System.out.println(o);
        System.out.println(i.getInn());
        i.show();

    }
}
