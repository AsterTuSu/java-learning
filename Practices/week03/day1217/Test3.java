package week03.day1217;

import java.util.LinkedHashMap;

public class Test3 {
    public static void main(String[] args) {
        //定义一个字符串数组
        String[] words = {
                "Java", "Spring", "Java",
                "MySQL", "Java", "Spring"
        };
        //需要统计数组中各个单词出现的次数
        //定义一个LinkedHashMap集合
        LinkedHashMap<String,Integer> word=new LinkedHashMap<>();
        for(int i=0;i<words.length;i++){
            String w = words[i];
            Integer count = word.get(w);
            if(count==null){
                word.put(w,1);
            }else{
                word.put(w,count+1);
            }
        }

        System.out.println(word);

    }
}
