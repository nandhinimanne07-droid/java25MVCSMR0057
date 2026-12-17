package week4;
class Tiger{
    void eat(){
        System.out.println("Simple eating");
    }
    void eat(String chicken){
        System.out.println(chicken);
    }
    void  eat(int biserli){
        System.out.println(biserli);
    }
}

public class AnimalEx {
    public static void main(String[] args) {
        Tiger obj= new Tiger();
        obj.eat();
        obj.eat("Sugana chicken");
        obj.eat(100);

    }
}
