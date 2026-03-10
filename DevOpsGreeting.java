import java.util.Scanner;

public class DevOpsGreeting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Asking for the user's name
        System.out.print("Please enter your name: ");
        String name = scanner.nextLine();

        // Displaying a greeting message
        System.out.println("\nHi " + name + "! Welcome to the world of DevOps! .");
        System.out.println("In DevOps, we focus on collaboration, automation, and continuous improvement to deliver high-quality software faster.");
        System.out.println("As a DevOps enthusiast, you will learn about various tools and practices that help streamline the software development lifecycle.");

        // Close the scanner after you're done using it
        scanner.close();

        // ...
    }
}