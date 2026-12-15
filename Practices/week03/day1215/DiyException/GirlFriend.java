package week03.day1215.DiyException;
public class GirlFriend {
    private String name;
    private int age;

    public GirlFriend() {
    }

    public GirlFriend(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        int len=name.length();
        if (len<3||len>10){
            //抛出异常
            throw new NameoutException(name+"姓名长度不符合要求");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age<18||age>40){
            throw new AgeoutException(age+"年龄范围不符合要求");
        }
        this.age = age;
    }
}
