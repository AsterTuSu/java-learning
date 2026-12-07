package week01.day1202;

public class Dog {
    private String name;
    private int age;
    double weight;
    String hairColor;


    //value表示将来要赋的值
    public void setName(String value) {
        name = value;
    }

    public String getName() {
        return name;
    }


    public void setAge(int value) {
        if (value > 0 && value < 16) {
            age = value;
        } else {
            System.out.println("年龄不合法");
        }
    }

    public int getAge() {
        return age;
    }


    //行为（方法）
    public void eat() {
        System.out.println("狗狗在吃东西");
    }
}
