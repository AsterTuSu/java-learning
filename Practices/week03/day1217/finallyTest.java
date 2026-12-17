package week03.day1217;

public class finallyTest {
    public static void main(String[] args) {
        try {
            System.out.println("try执行");
        } catch (RuntimeException e) {
            System.out.println("catch执行");
        } finally {
            System.out.println("finally执行");
        }

    }
}
