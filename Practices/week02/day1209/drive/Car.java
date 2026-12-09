package week02.day1209.drive;

public class Car extends Way{
    public Car() {
    }

    public Car(String name, double speed) {
        super(name, speed);
    }

    @Override
    public void move() {
        System.out.println("使用"+getName()+"的汽车在"+getSpeed()+"km/h的速度移动");
    }

    public void honk(){
        System.out.println("可以使用鸣笛");
    }
}
