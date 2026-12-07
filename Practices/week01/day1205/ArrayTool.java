package week01.day1205;

public class ArrayTool {
    private ArrayTool(){}
    public static int Sum(int[] arr){
        int sum=0;
        for(int i =0; i<arr.length;i++){
            sum+=arr[i];
        }
        return sum;
    }

    public static int Max(int[] arr){
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }

    public static double avg(int[] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        return (double) sum/arr.length;
    }

}
