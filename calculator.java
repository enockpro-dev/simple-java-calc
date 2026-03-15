import java.util.Scanner;
public class calculator {

    public static void main(String[] args) {
        Scanner h = new Scanner(System.in);
        
        System.out.println("Enter  the first number:");
        double x =h.nextDouble();
        System.out.println("Enter  the second number:");
        double y = h.nextDouble();
        System.out.println("enter operator (+, -, *, /)");
        char op = h.next().charAt(0);
        switch (op) {
            case '+':
                System.out.println(x + y);
                break;
            case '-':
                System.out.println(x - y);
                break;
            case '*':
                System.out.println(x * y);
                break;
            case '/':
                if (y != 0) {
                    System.out.println(x / y);
                } else {
                    System.out.println("math error");
                }
                break;
            default:
                System.out.println("Invalid operator");
                break;
        }
    }
}