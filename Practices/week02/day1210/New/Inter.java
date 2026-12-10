package week02.day1210.New;

public interface Inter {
    public abstract void method1();
    public abstract void method2();
    //新特性可以添加默认方法，但是必须是public default
    public default void newAdd(){
        System.out.println("新添加的方法");
    }
}
