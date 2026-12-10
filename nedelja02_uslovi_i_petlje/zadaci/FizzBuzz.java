import java.util.Scanner;

// djeljiv sa 5 -> Fizz, sa 3 -> Buzz, sa oba -> FizzBuzz
public class FizzBuzz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi broj N: ");
        int n = sc.nextInt();
        if (n % 3 == 0 && n % 5 == 0)
            System.out.println("FizzBuzz");
        else if (n % 5 == 0)
            System.out.println("Fizz");
        else if (n % 3 == 0)
            System.out.println("Buzz");
        else
            System.out.println(n);
    }
}
