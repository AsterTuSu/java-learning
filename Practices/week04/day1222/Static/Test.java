package week04.day1222.Static;

public class Test {
    public static void main(String[] args) {
        Outer.Inner inner=new Outer.Inner();
        inner.show();
        Outer.Inner.show2();
    }
}
