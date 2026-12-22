package week04.day1222;

import java.util.Arrays;
import java.util.Comparator;

public class LambdaTest {
    public static void main(String[] args) {
        Integer[] arr={1,2,3,4,5,6,7,8,9,10};
        Arrays.sort(arr, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1-o2;
            }
        });
        // 使用lambda表达式
        Arrays.sort(arr,(o1,o2)->
                {
                return o1-o2;
            }
        );

        //lambda表达式简化
        Arrays.sort(arr,(o1,o2)->o1-o2);


        System.out.println(Arrays.toString(arr));
    }
}
