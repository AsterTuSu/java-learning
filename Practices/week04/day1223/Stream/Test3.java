package week04.day1223.Stream;

import java.util.stream.Stream;

public class Test3 {
    public static void main(String[] args) {
        //零散数据如何获取Stream流  （同种类型）
        Stream.of(1,2,3,4,5).forEach(name-> System.out.println(name));
        System.out.println("-----------------------");

        Stream.of("a","b","c","d","e").forEach(name-> System.out.println(name));

    }
}
