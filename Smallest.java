import java.util.Scanner;
public class Smallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        System.out.println("Enter 5 elements:");

        for(int i = 0; i < 5; i++) {
           a[i] = sc.nextInt();
        }

        int min = a[0];
        for(int i = 1; i < 5; i++) {
        
            if(a[i] < min) {
            
                min = a[i];
            }
        }

        System.out.println("Smallest element = " + min);
    }
}
    
