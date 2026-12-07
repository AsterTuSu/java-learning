package week01.day1205;

public class Counter {
    private static int count;
    private String name;


    public Counter(){
        this("未命名");

    }

    public Counter(String name){
        this.name = name;
        count++;

    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }


    public static int getCount(){
        return count;
    }


}
