package week03.day1219.Treeset;

import java.util.Comparator;
import java.util.TreeSet;

public class Test2 {
    public static void main(String[] args) {
        //比较器排序
        TreeSet<String> st=new TreeSet<>(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                int i=o1.length()-o2.length();
                if(i==0){
                    return o1.compareTo(o2);
                }
                return i;
            }
        });

        st.add("aaa");
        st.add("bb");
        st.add("ac");
        st.add("casd");
        st.add("asdada");

        System.out.println(st);
    }
}
