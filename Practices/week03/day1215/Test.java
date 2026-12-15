package week03.day1215;

public class Test {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,6,7,8,9,10};


        try {
            System.out.println(a[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
//            String message = e.getMessage();
//            System.out.println(message);
//            String toString = e.toString();
//            System.out.println(toString);

            e.printStackTrace();//仅仅打印信息，不会停止程序运行
        }


        System.out.println("看看这行语句是否执行");



    }
}
