package week02.day1207.Shopping;

public class Goods {
    String name;
    double price;
    public double pay(){
        if(price<1000 && price>=0){
            return price;
        }else if(price>=1000 && price<5000){
            return price*0.9;
        }else if(price>=5000 && price<10000){
            return price*0.8;
        }else if (price>=10000){
            return price*0.7;
        }else {
            return 0;
        }




    }
}
