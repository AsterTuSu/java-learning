package week01.day1205;

public class TicketTest {

    public static void main(String[] args){
        Ticket t1=new Ticket("复仇者联盟");
        System.out.println(t1.getName()+t1.getId()+" "+Ticket.getTotalCount());
        Ticket t2=new Ticket("蜘蛛侠");
        System.out.println(t2.getName()+t2.getId()+" "+Ticket.getTotalCount());
        Ticket t3=new Ticket("钢铁侠");
        System.out.println(t3.getName()+t3.getId()+" "+Ticket.getTotalCount());

        System.out.println(Ticket.getTotalCount());
    }
}
