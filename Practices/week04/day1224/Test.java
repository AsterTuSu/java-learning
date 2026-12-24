package week04.day1224;

import java.util.Arrays;
import java.util.Comparator;

public class Test {
    public static void main(String[] args) {
        //新建一个数组按倒序排列
        Integer[] arr={1,2,3,4,5,6,7,8,9,10};

        //匿名内部类
        Arrays.sort(arr, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2-o1;
            }
        });


        //Lambada表达式
        Arrays.sort(arr,(Integer o1,Integer o2)->{
            return o2-o1;
        });


        //Lambda省略格式
        Arrays.sort(arr,(o1,o2)->o2-o1);

        //方法引用

        //表示引用Test类中的ssss方法
        //把这个方法当作抽象方法的方法体
        Arrays.sort(arr,Test::ssss);

        System.out.println(Arrays.toString(arr));
    }
    public static int ssss(int a,int b){
        return b-a;
    }
}


