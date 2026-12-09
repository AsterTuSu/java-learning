package week02.day1209.drive;

public class Bike extends Way{
    public Bike() {
    }

    public Bike(String name, double speed) {
        super(name, speed);
    }

    @Override
    public void move() {
        System.out.println("使用"+getName()+"的自行车在"+getSpeed()+"km/h的速度移动");
    }

    public void ringBell(){
        System.out.println("可以使用响铃");
    }
}
