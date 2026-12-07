package week01.day1205;

public class Circle {
    private  double radius;
    private static final double PI=3.14;


    //构造方法
    public Circle(){

    }

    public Circle(double radius){
        this.radius = radius;
    }

    //get和set方法
    public double getRadius(){
        return radius;
    }

    public void setRadius(double radius){
        this.radius = radius;
    }

    public double getPI() {
        return PI;
    }

    //行为
    public double getArea(){
        return PI*radius*radius;
    }

    public double getPerimeter(){
        return 2*PI*radius;
    }

}
