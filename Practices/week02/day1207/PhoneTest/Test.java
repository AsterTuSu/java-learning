package week02.day1207.PhoneTest;

public class Test {
    public static void main(String[] args){
        No1Phone p1=new No1Phone();
        p1.call();
        System.out.println("----------------");
        No2Phone p2=new No2Phone();
        p2.call();
        p2.sendMessage();
        System.out.println("----------------");
        No3Phone p3=new No3Phone();
        p3.call();
        p3.sendMessage();
        p3.playGame();
    }
}
