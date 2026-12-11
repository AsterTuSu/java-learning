package week02.day1211;
//导包，定位Random类的位置
//什么情况下不需要导包
//情况一：使用本包中的类
//情况二：使用Java.lang包中的类
//其他所有情况下，都需要导包
import java.util.Random;

public class Test1 {
    //查询api文档，使用Random类获取生成随机小数的方法
    public static void main(String[] args) {
        Random r=new Random();
        //调用方法
        double a = r.nextDouble();
        System.out.println(a);

    }
}
