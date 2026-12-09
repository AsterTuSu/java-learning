package week02.day1209.Test1;

public class Test {
    public static void main(String[] args) {
     Animal a=new Cat("小白","黑色");
     System.out.println(a.getName()+" "+a.getColor());
     a.move();
     a.drink();
     System.out.println("----------------");
     Animal a1=new Dog("小黑","白色");
     System.out.println(a1.getName()+" "+a1.getColor());
     a1.move();
     a1.drink();


    }
}
