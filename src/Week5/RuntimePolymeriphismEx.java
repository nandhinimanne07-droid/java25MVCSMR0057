package Week5;
class NandiniDad{
    void laddu(){
        System.out.println("NandiniDad Won");
    }
}
class Nandini extends NandiniDad{
    void laddu(){
        System.out.println("Nandini Won");
    }
    void jumka(){
        System.out.println("lakeme jumka");
    }
}

public class RuntimePolymeriphismEx {
    public static void main(String[] args ) {

//        NandiniDad obj1=new NandiniDad();
        Nandini obj2 = new Nandini();


        NandiniDad obj = new Nandini();
        obj.laddu();
        obj2.jumka();
    }
}
/*
NandiniDad obj =  new Nandini();
reference          actual

 */



