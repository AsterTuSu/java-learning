package week01.day1205;

public class OrderStatusTest {
    public static void main(String[] args) {
        OrderStatus o1 = OrderStatus.PENDING;
        System.out.println(o1.getName());

        System.out.println("---------------------");

        OrderStatus[] values = OrderStatus.values();
        for (int i = 0; i < values.length ; i++) {
            System.out.print(values[i]);
            System.out.print(" ");

        }
        System.out.println(" ");

        System.out.println("---------------------");

        OrderStatus a1 = OrderStatus.valueOf("PENDING");
        System.out.println(a1);

        System.out.println("---------------------");


        switch (o1){
            case PENDING -> System.out.println("待支付");
            case PAID -> System.out.println("已支付");
            case SHIPPED -> System.out.println("已发货");
            case COMPLETED -> System.out.println("已完成");
            case CANCELLED -> System.out.println("已取消");
        }
    }
}
