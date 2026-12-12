package week02.day1212;

public class Test1 {
    public static void main(String[] args){
        String a="12323123";
        String b= a.substring(1,3);
        System.out.println(b);

        System.out.println(b+"*****");


        String c="你玩的好菜啊，TMD";
        String abc = c.replace("TMD", "*****");
        System.out.println(abc);

        StringBuilder sb=new StringBuilder();
        sb.append("abc");
        sb.reverse();//反转
        String ddd = sb.toString();//转换为字符串
        System.out.println(sb);
        System.out.println(ddd);
        StringBuilder numbers = new StringBuilder();

        for (int i = 1; i <= 5; i++) {
            if (i<5){
                numbers.append(i).append(',');
            }else {
                numbers.append(i);
            }

        }

        System.out.println(numbers);

        System.out.println("----------------");


        String text = "Java-Backend-Java";

        System.out.println(text.indexOf("Backend")); // 5
        System.out.println(text.indexOf("Python"));  // -1
        System.out.println(text.contains("Backend")); // true
    }
}
