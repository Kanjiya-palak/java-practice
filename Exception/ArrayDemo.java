import java.util.Scanner;
import java.util.InputMismatchException;

public class ArrayDemo {
    
    public static void main(String[] args)
    {
        int[] numbers = {10, 20, 30, 40, 50};

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter array index: ");
            int index = sc.nextInt();

            System.out.println("Value: " + numbers[index]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index!");
        }
        catch (InputMismatchException e) {
            System.out.println("Error: Enter an integer!");
        }
        finally {
            System.out.println("Array operation completed.");
            sc.close();
        }
    
    }
}
