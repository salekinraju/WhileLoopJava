import java.util.Scanner;

public class PracticeTwo {

    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        int age = 0;

        System.out.println("Enter your age: ");
        age = scanner.nextInt();

        while(age < 0 ){
            System.out.println("Your age cannot be negative!");
            System.out.println("Enter your age: ");
            age = scanner.nextInt();
        }

        System.out.println("You are " + age + " year/s old.");

        scanner.close();

    }
}
