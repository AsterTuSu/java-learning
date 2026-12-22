package week04.day1222.Oout;

public class Out {
    int a=10;

//protect 修饰只能在本包和其他包的子类中使用
//    private
        class Inner{
            int a=20;

    }

    public Inner getInn(){
        return new Inner();

    }
    public void show(){
            int a=30;
        System.out.println(a);
        System.out.println(this.a);
        System.out.println(Out.this.a);
    }
}
