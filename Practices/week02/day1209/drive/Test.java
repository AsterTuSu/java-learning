package week02.day1209.drive;

public class Test {
    public static void main(String[] args) {
        Way[] ways={
                new Car("奔驰",120),
                new Bike("贵族",20)
        };
        Person p=new Person();
        for (int i=0;i<ways.length;i++){
            p.useWay(ways[i]);
//            if(ways[i] instanceof Bike){
//                Bike b=(Bike)ways[i];
//                b.ringBell();
//            }else if(ways[i] instanceof Car){
//                Car c=(Car)ways[i];
//                c.honk();
//            }else {
//                System.out.println("未知的交通工具");
//            }
            System.out.println("------------------------");
        }


        Person p1=new Person();
        Way w=new Bike("贵族",20);
        p1.useWay(w);
//        Bike b=(Bike)w;
//        b.ringBell();
        System.out.println("------------------------");

        Person p2=new Person();
        Way w1=new Car("奔驰",120);
        p2.useWay(w1);
//        Car c=(Car)w1;
//        c.honk();

    }
}
