package Week5;
class Sherni{
    void eatingGame(){
        System.out.println("Sherni won");

    }
}
class PuliBidda extends  Sherni{
    void eatingGame() {
        System.out.println("PuliBidda Won");

    }
}
class PulichinnaBidda extends  PuliBidda{
    void eatingGame() {
        System.out.println("PulichinnaBidda Won");

    }
}

public class TigerFamilyEx {
     public static void main(String[] args) {
         Sherni obj1=new PulichinnaBidda();//
         obj1.eatingGame();//
         Sherni obj2= new PuliBidda();
         obj2.eatingGame();

    }
}

