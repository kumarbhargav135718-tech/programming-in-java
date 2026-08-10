import java.util.Scanner;

class PersonalInfo
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your city: ");
        String city = sc.next();

        System.out.print("Enter your mobile number: ");
        long mobile = sc.nextLong();

        System.out.println("\n--- Personal Information ---");
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("City   : " + city);
        System.out.println("Mobile : " + mobile);
    }
}