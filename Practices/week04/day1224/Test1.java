package week04.day1224;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;

public class Test1 {
    public static void main(String[] args) {
        ArrayList<String> num=new ArrayList<>();
        Collections.addAll(num,"1","2","3","4","5","6","7","8","9","10");
        //引用静态方法把他们变成int类型

        num.stream().map(new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                return Integer.parseInt(s);
            }
        }).forEach(s->System.out.println(s));


        //简化
        num.stream().map(Integer::parseInt).forEach(s->System.out.println(s));
    }
}
