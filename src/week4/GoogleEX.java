package week4;
class  GoogleAccount{
    int id;
    String password;

    public int getId() {
        return id;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public GoogleAccount(int id, String password) {
        this.id = id;
        this.password = password;
    }
}

public class GoogleEX {
    public static void main() {
        GoogleAccount obj =new GoogleAccount(101,"1234");
        System.out.println(obj.id);
        System.out.println(obj.password);
    }
}
