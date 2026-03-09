import java.util.Scanner;

public class random {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        int min = 900000;
        int max = 100000;
        //This Can be done in the projects like Random code Generations 

        int randomNum = (int)(Math.random() * (max - min + 1)) + min;
        //so let say a user will enter the Details to get the verification code

        String name=in.nextLine();
        String email=in.nextLine();

        System.out.println("Welcome : "+name);
        System.out.println("Your email is "+email);

        System.out.println("The Verifcation Code is "+randomNum);
        in.close();
    }
}