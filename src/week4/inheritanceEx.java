package week4;
class Nandudad{
    int height(){
        return 7;
    }


}
class Nandu extends Nandudad{
    int height(){
        return 6;
    }
}

public class inheritanceEx {
     public static void main() {
        Nandu obj=new Nandu();
         System.out.println(obj.height());
    }
}
