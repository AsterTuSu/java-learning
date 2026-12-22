package week04.day1222.Niming;

public class Test {
    public static void main(String[] args) {
        Swim s= new Swim(){
            @Override
            public void swim() {
                System.out.println("重写了游泳");
            }
        };

        s.swim();




    }
}



