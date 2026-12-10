package week02.day1210.New;

public class InterImp  implements Inter{
    @Override
    public void method1() {
        System.out.println("方法1");
    }

    @Override
    public void method2() {
        System.out.println("方法2");
    }

    @Override
    public void newAdd() {
        System.out.println("重写了新添加的方法");
    }
}
