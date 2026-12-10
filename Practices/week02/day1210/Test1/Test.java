package week02.day1210.Test1;

public class Test {
    public static void main(String[] args){
        Animal[] animals = {
                new Dog("小黑","白色"),
                new Rabbit("小白","黑色"),
                new Frog("小青","绿色")
        };

        Use use=new Use();

        for (int i=0;i<animals.length;i++){
            System.out.println("动物的名字是："+animals[i].getName()+"，颜色是："+animals[i].getColor()+"");
            animals[i].eat();
            use.use(animals[i]);

        }
    }
}
