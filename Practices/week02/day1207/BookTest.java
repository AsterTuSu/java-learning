package week02.day1207;

public class BookTest {
    //创建一个Book对象存放书名和价格
    //使用Test类进行测试
    public static void main(String[] args) {
        Book b1=new Book("Java从入门到精通",100);
        Book b2=new Book("钢铁是怎样炼成的",50);
        Book b3=new Book();

        b1.show();
        b2.show();
        b3.show();
    }


}
