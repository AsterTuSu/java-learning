package week04.day1221;

public class Test {
    public static void main(String[] args) {
        Box<String> box = new Box<>("hello");
        System.out.println(box);

        Box<Integer> box1 = new Box<>(100);
        System.out.println(box1);
    }
}
