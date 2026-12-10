package week02.day1210.Test1;

public class Use {
    public void use(Animal animal){
        if (animal instanceof Dog){
            Dog dog=(Dog) animal;
            dog.swim();
        }else if (animal instanceof Frog){
            Frog frog=(Frog) animal;
            frog.swim();
        }else {
            return;
        }
    }
}
