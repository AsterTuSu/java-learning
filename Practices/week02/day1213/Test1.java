package week02.day1213;

import java.util.ArrayList;

public class Test1 {
    public static void main(String[] args){
        ArrayList<Integer> integers= new ArrayList<>();

        integers.add(1);
        integers.add(233);
        integers.add(2,333);
        System.out.println(integers);
        System.out.print("[");
        for (int i = 0; i < integers.size(); i++) {


            if (i<integers.size()-1){
                System.out.print(integers.get(i)+",");
            }else {
                System.out.println(integers.get(i)+"]");
            }

        }
    }
}
