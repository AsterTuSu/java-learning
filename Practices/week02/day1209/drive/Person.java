package week02.day1209.drive;

public class Person {
    public void useWay(Way way){
        way.move();
        if(way instanceof Bike){
            Bike b=(Bike)way;
            b.ringBell();
        }else if(way instanceof Car){
            Car c=(Car)way;
            c.honk();
        }else {
            System.out.println("未知的交通工具");
        }
    }
}
