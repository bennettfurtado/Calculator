import java.util.Scanner;
public class SimpleCalculator{
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.print("Enter the first number: ");
        double num1=scanner.nextDouble();
        System.out.print("Enter the second number: ");
        double num2=scanner.nextDouble();
        System.out.print("Enter the operation you want to peform('+','-','*','/'): ");
        char operator=scanner.next().charAt(0);
        switch (operator) {
            case '+':
                System.out.printf("The result is %.2f%n", (num1+num2));
                break;
            case '-':
                System.out.printf("The result is %.2f%n", (num1-num2));
                break;
            case '*':
                System.out.printf("The result is %.2f%n", (num1*num2));
                break;
            case '/':
                if(num2!=0){
                    System.out.printf("The result is %.2f%n", (num1/num2));
                    break;
                }
                else{
                    System.out.println("Division by zero is not allowed.");
                }
                break;
            default:
                    System.out.println("Invalid operator entered.");
            }
            scanner.close();
        }
    }