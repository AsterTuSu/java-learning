package week01.day1205;

public class Ticket {
    private String name;
    private final int id;
    private static int totalCount;


    public Ticket(){
        this("未命名");

    }
    public Ticket(String name){
        this.name = name;
        totalCount++;
        this.id = totalCount;

    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }



    public int getId(){
        return id;
    }

    public static int getTotalCount(){
        return totalCount;
    }

}
