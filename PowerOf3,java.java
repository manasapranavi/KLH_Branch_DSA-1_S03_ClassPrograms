import java.util.Scanner;

class PowerOf3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the power: ");
        int n = sc.nextInt();
        int output = 1;

        for (int i = 1; i <= n; i++) {
            output = output * 3;
        }
        System.out.println("3^" + n + " = " + output);
    }
}