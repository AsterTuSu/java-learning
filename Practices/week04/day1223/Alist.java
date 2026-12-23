package week04.day1223;

import java.util.ArrayList;

public class Alist {
    public static void main(String[] args) {
        ArrayList<String> arrayList=new ArrayList<>();
        arrayList.add("张无忌");
        arrayList.add("周芷若");
        arrayList.add("赵敏");
        arrayList.add("张三丰");
        arrayList.add("张翠山");
        arrayList.add("张强");


        arrayList.stream().filter(name->name.contains("张")).filter(name->name.length()==3).forEach(name-> System.out.println(name));

//        ArrayList<String> brr=new ArrayList<>();
//        for (String s : arrayList){
//            if (s.contains("张")){
//                System.out.println(s);
//                brr.add(s);
//            }
//
//        }
//
//
//
//        System.out.println("-----------------------");
//
//        System.out.println(brr);
//
//        System.out.println("-----------------------");
//
//        ArrayList<String> crr=new ArrayList<>();
//        for (String s : brr){
//            int length = s.length();
//            if (length ==3){
//                crr.add(s);
//            }
//
//        }
//        System.out.println(crr);

    }
}
