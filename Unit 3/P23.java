import java.util.Scanner;
public class ArithmeticExceptionDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter divisor: "); int b=sc.nextInt();
        try { System.out.println("Result = "+(100/b)); }
        catch (ArithmeticException e) { System.out.println("Cannot divide by zero"); }
        sc.close();
    }
}
