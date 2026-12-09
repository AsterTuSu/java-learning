package week02.day1209.Test1;

public  class Cat extends Animal{
    public Cat() {
    }

    public Cat(String name, String color) {
        super(name, color);
    }

    @Override
    public void move() {
        System.out.println("猫吃鱼、猫抓老鼠");
    }
}
