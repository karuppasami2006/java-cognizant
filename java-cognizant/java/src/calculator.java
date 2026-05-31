import java.util.*;
public class calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter value for a :");
        int a=sc.nextInt();
        System.out.println("Enter value for b :");
        int b=sc.nextInt();
        System.out.println("Enter 1 for Addition");
        System.out.println("Enter 2 for Subtraction");
        System.out.println("Enter 3 for Multiplication");
        System.out.println("Enter 4 for Division");
        int c=sc.nextInt();
        switch(c){
            case 1:
                System.out.println(a+b);
                break;
                case 2:
                    System.out.println(a-b);
                    break;
                    case 3:
                        System.out.println(a*b);
                        break;
                        case 4:
                            System.out.println(a/b);
                            break;
                            default:
                                System.out.println("Invalid Input");
        }
    }
}
