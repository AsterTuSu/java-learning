package week02.day1207;

public class Book {
    private String title;
    private double price;

    public Book(){
        this("未命名", 0.0);

    }

    public Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void show(){
        System.out.println("书名："+title+"\t价格："+price);
    }
}
