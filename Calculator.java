import java.util.Scanner;
public class Calculator
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("=======Calculator=======");
        System.out.println();
        while(true)
        {
            double a=0;
            double b=0;
            try
            {
                System.out.print("Enter first number : ");
                a= sc.nextDouble();

                System.out.print("Enter second number : ");
                b= sc.nextDouble();
            }
            catch(Exception e)
            {
                System.out.println("Please enter valid numbers ");
                sc.nextLine();
                continue;
            }

            System.out.println();
            System.out.println("Choose operation to perform (+   -    *   /   %   ^) ");
            System.out.print("Enter your choice: ");
            char ch = sc.next().charAt(0);

            switch(ch)
            {
                case '+':
                    System.out.println(a+" + "+b+" = "+(a+b));
                    break;
                case '-':
                    System.out.println(a+" - "+b+" = "+(a-b));
                    break;
                case '*':
                    System.out.println(a+" * "+b+" = "+(a*b));
                    break;
                case '/':
                    if(b==0)
                    {
                        System.out.println("Cannot divide by zero");
                    }
                    else
                    {
                        System.out.println(a+" / "+b+" = "+(a/b));
                    }
                    break;
                case '%':
                    System.out.println(a+" % "+b+" = "+(a%b));
                    break;
                case '^':
                    System.out.println(a+" ^ "+b+" = "+(Math.pow(a,b)));
                    break;   
                default:
                    System.out.println("Invalid Operator! Choose the correct one.");
                    break;
            }
            System.out.println("Do you want to continue (Y/N)");
            char choice= sc.next().charAt(0);
            if (choice=='N' || choice=='n' )
            {
                break;
            }
        }
        sc.close();
    }
}