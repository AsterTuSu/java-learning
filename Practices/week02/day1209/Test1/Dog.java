package week02.day1209.Test1;

public  class Dog extends Animal{
    public Dog() {
    }

    public Dog(String name, String color) {
        super(name, color);
    }

    @Override
    public void move() {
        System.out.println("狗吃骨头、狗看家");
    }
}
