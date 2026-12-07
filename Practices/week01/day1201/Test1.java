package week01.day1201;

public class Test1 {
    //目标编写两个方法，第一个是返回一个数组的累加值
    public static void main(String[] args){
        int [] arr={72,88,95};
        int [] brr={80,70,90};
        int [] crr={-5,-3};
        System.out.println(getSum(arr));
        System.out.println(getMax(arr));

        System.out.println(getSum(brr));
        System.out.println(getMax(brr));

        System.out.println(getSum(crr));
        System.out.println(getMax(crr));
    }

    public static int getSum(int[] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];

        }
        return sum;
    }

//第二个求数组的最大值
    public static int getMax(int[] arr){
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if (arr[i]>max){
                max=arr[i];
            }

        }
        return max;
    }
}
