import java.util.Scanner;

public class A466 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();

        int fullTickets = n / m;
        int remaining = n % m;

        int option1 = fullTickets * b + remaining * a;
        int option2 = (fullTickets + 1) * b;
        int option3 = n * a;

        System.out.println(Math.min(option1, Math.min(option2, option3)));

        sc.close();
    }
}