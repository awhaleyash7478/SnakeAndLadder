import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        UserRegistration userObj=new UserRegistration(sc);
        userObj.registerUser();
    }


    
}
