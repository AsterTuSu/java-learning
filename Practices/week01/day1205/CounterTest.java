package week01.day1205;

public class CounterTest {
    public static void main(String[] args) {
        Counter c1 = new Counter("第一个");
        Counter c2 = new Counter("第二个");
        Counter c3 = new Counter("第三个");

        System.out.println(Counter.getCount());
    }
}
