package week02.day1209.s1;

public class StudentManager {

    //定义一个方法表示注册用户
    //参数是Person类型  可以传递Person类的对象和它的子类对象
    public void register(Person person){
        System.out.println("姓名为"+person.getName()+"的用户注册成功，账号为"+person.getAccount()+"，密码为"+person.getPassword()+"仅自己可见");
        //传递不同的对象，调用不同类里面的work方法
        person.work();

    }
}
