import java.util.Scanner;

public class Output{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your favourite subject : ");
        String subject=sc.nextLine();
        System.out.println("Your favourite subject is : " + subject);
    }
}
