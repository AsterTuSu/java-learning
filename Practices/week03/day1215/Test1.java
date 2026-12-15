package week03.day1215;

public class Test1 {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,6,7,8,9,10};

        int max= 0;
        try {
            max = getMax(a);
        } catch (NullPointerException e) {
            System.out.println("空指针异常");
        }
        System.out.println("max="+max);

    }

    public static int getMax(int arr[]) throws NullPointerException{
        //手动创建一个异常对象，并把这个异常交给方法调用者处理
        //此时方法会结束，下面的方法不会再执行了
        if (arr ==null){
            throw new NullPointerException();
        }
        int max=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>max){
                max=arr[i];
            }

        }
        return max;
    }
}
