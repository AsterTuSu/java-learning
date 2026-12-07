package week01.day1202;

public class Test1 {
    //利用面向对象思想表示狗狗（名字、年龄、体重、毛发颜色）
    //利用面向对象思想表示学生  （名字、性别、年龄、身高）
    //表示手机（品牌、颜色、价格）
    public static void main(String[] args) {
        //创建一个对象
        Dog d = new Dog();
        //给对象的属性赋值
        d.setName("小黑");
        d.setAge(2);
        d.weight = 30.2;
        d.hairColor = "黑色";
        //打印
        System.out.println("狗的名字是" + d.getName());
        System.out.println("狗的年龄是" + d.getAge());
        System.out.println("狗的体重是" + d.weight);
        System.out.println("狗的毛发颜色是" + d.hairColor);

        //调用行为（方法）
        d.eat();

        System.out.println(d.getName() + "在吃东西 " + "年龄是" + d.getAge() + "岁");

        Student a = new Student();
        a.name = "张三";
        a.sex = "男";
        a.age = 18;
        a.height = 1.78;
        System.out.println("学生的名字是" + a.name);
        System.out.println("学生的性别是" + a.sex);
        System.out.println("学生的年龄是" + a.age);
        System.out.println("学生的身高是" + a.height);

        Phone p = new Phone();
        p.brand = "苹果";
        p.color = "白色";
        p.price = 9999.99;
        System.out.println("手机的品牌是" + p.brand);
        System.out.println("手机的颜色是" + p.color);
        System.out.println("手机的价格是" + p.price);
    }

}