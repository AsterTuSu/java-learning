package week02.day1207.Shopping;

public class Test {
    public static void main(String[] args) {
        Phone p=new Phone();
        p.name="OppoR11";
        p.price=5000;
        p.pay();
        System.out.println("商品名称是"+p.name+"商品价格是"+p.price+"实际应支付"+p.pay());
        System.out.println("-----------------");

        iPad i=new iPad();
        i.name="iPad";
        i.price=10000;
        i.pay();
        System.out.println("商品名称是"+i.name+"商品价格是"+i.price+"实际应支付"+i.pay());
        System.out.println("-----------------");

        LapTop l=new LapTop();
        l.name="MacBook Air";
        l.price=3000;
        l.pay();
        System.out.println("商品名称是"+l.name+"商品价格是"+l.price+"实际应支付"+l.pay());


    }
}
