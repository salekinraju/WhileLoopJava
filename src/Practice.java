import java.util.Scanner;

public class Practice {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        String userResponse = "";

        while (!userResponse.equals("Q")) {
            System.out.println("You are playing a game!");
            System.out.println("Press Q to quit the game.");
            userResponse = scanner.next().toUpperCase();


        }
        System.out.println("You have quit the game! :(");

        scanner.close();
    }

}
