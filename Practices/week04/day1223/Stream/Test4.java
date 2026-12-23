package week04.day1223.Stream;

import java.util.ArrayList;
import java.util.Arrays;

public class Test4 {
    public static void main(String[] args) {
        ArrayList<String> list=new ArrayList<>();
        list.add("张无忌");
        list.add("周芷若");
        list.add("赵敏");
        list.add("张三丰");
        list.add("张翠山");


        long count = list.stream().count();
        System.out.println(count);


        Object[] array = list.stream().toArray();
        System.out.println(Arrays.toString(array));


        String[] array1 = list.stream().toArray(value -> new String[value]);

        System.out.println(Arrays.toString(array1));
    }
}
