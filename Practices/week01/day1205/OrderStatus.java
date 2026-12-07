package week01.day1205;

public enum OrderStatus {
    PENDING("待支付"),
    PAID("已支付"),
    SHIPPED("已发货"),
    COMPLETED("已完成"),
    CANCELLED("已取消");
    private final String name;

    private OrderStatus(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }



}
