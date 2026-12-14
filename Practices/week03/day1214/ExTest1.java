package week03.day1214;

public class ExTest1 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9,10};



        try{
            //可能出现异常的代码
            System.out.println(arr[10]);
        }catch (ArrayIndexOutOfBoundsException e){//填写出现的异常 并命名
            //如果出现了异常，我该如何处理
            System.out.println("数组越界异常");

        }


        System.out.println("是否执行");
    }
}
