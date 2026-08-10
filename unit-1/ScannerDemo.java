import java.util.Scanner;

class ScannerDemo
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter integer: ");
        int a = sc.nextInt();

        System.out.print("Enter float: ");
        float b = sc.nextFloat();

        System.out.print("Enter double: ");
        double c = sc.nextDouble();

        System.out.print("Enter name: ");
        String name = sc.next();

        System.out.println("\n--- Values ---");
        System.out.println("Integer = " + a);
        System.out.println("Float   = " + b);
        System.out.println("Double  = " + c);
        System.out.println("Name    = " + name);
    }
}