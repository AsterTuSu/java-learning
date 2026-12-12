package week02.day1212;

public class Test {
    public static void main(String[] args) {
        String a ="123";
        String b=new String("123");

        System.out.println(a==b);
        System.out.println(a.equals(b));
        System.out.println(a.equalsIgnoreCase(b));


        String c="123456";
        char num=c.charAt(0);
        System.out.println(num);
        System.out.println("---------------------");

        for(int i=0;i<c.length();i++){
            System.out.println(c.charAt(i));
        }


    }
}
