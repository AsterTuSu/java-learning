package week02.day1207.Shopping;

public class Phone extends Goods{

    @Override
    public double pay() {
//        if(price<1000 && price>=0){
//            return price*0.9;
//        }else if(price>=1000 && price<5000){
//            return price*0.9*0.9;
//        }else if(price>=5000 && price<10000){
//            return price*0.8*0.9;
//        }else if (price>=10000){
//            return price*0.7*0.9;
//        }else {
//            return 0;
//        }
        double pay=super.pay();
        pay=pay*0.9;
        return pay;

    }
}
