package week02.day1211;

public class StringPractice {
    public static void main(String[] args) {
        String a = "Java";
        String b = new String("Java");

        System.out.println(a == b);
        System.out.println(a.equals(b));

        String text = "Hello";
        System.out.println(text.length());

        for (int i = 0; i < text.length(); i++) {
            System.out.println(text.charAt(i));


        }
        System.out.println(text.toUpperCase());
        System.out.println(text.contains("o"));
    }
}
