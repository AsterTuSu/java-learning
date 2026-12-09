package week02.day1209.drive;

public class Way {
    private String name;
    private double speed;

    public Way() {
    }

    public Way(String name, double speed) {
        this.name = name;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    //行为
    public void move(){
        System.out.println("移动");
    }
}
