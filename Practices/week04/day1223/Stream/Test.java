package week04.day1223.Stream;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.stream.Stream;

public class Test {
    public static void main(String[] args) {
        //1.单列集合获取stream流
        ArrayList<String> arrayList = new ArrayList<>();
        Collections.addAll(arrayList,"a","b","c","d","e");
        //获取到一条流水线，并把集合中的数据放在流水线上
        Stream<String> stream1 = arrayList.stream();
        //使用终结方法打印stream流中的数据
        stream1.forEach(name-> System.out.print(name));
    }
}
