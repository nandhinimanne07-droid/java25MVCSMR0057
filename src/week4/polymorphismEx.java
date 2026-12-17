package week4;
class Mat{
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b, int c){
        return a+b+c;
    }
}
public class polymorphismEx {
    public static void main(String[] args) {
        Mat obj =new Mat();
        System.out.println(obj.add(10,20));
        System.out.println(obj.add(10,20,30));
    }
}
/*
polymorphism -2 types
Compiletime Polymorphism(method overloading)
Runtime polymorphism(method overriding)
--------------------------
complieTime polymorphism(method overloading)
--------------------
same class
method name should be same
return type should be same
no of parameters should be different
------------------------------------------
Runtime polymorphism (method overloading)
-----------------------------------------
multiple classes
method name should be same
return type should be same
no of parameters should be same
 */
