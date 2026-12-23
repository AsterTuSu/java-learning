package week04.day1223.Stream;

import javax.naming.Name;
import java.util.Arrays;

public class Test2 {
    public static void main(String[] args) {
        //数组如何获取Stream流
        int[] arr={1,2,3,4,5};
        //获取Stream流
        Arrays.stream(arr).forEach(Name-> System.out.println(Name));
    }
}
