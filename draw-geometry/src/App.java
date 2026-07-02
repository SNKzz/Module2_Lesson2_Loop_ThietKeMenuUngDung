import java.util.Scanner;

public class App {
 public static void draw_triangle() {
        System.out.println("******");
        System.out.println("*****");
        System.out.println("****");
        System.out.println("***");
        System.out.println("**");
        System.out.println("*");
    }

    public static void draw_square() {
        System.out.println("* * * * * *");
        System.out.println("* * * * * *");
        System.out.println("* * * * * *");
        System.out.println("* * * * * *");
        System.out.println("* * * * * *");
        System.out.println("* * * * * *");
    }

    public static void draw_rectangle() {
        System.out.println("* * * * * *");
        System.out.println("* * * * * *");
        System.out.println("* * * * * *");
    }

    public static void create_menu() {
        System.out.println("-------- Menu ---------");
        System.out.println("1. Draw the triangle");
        System.out.println("2. Draw the square");
        System.out.println("3. Draw the rectangle");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 1;
        while (choice != 0) {
            create_menu();
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("=> Invalid choice !");
            }

            switch (choice) {
                case 1:
                    draw_triangle();
                    break;
                case 2:
                    draw_square();
                    break;
                case 3:
                    draw_rectangle();
                    break;
                case 0:
                    System.out.println("-------------- BYE ! -------------");
                    return;
                default:
                    System.out.println("=> Wrong choice, pls try again!");
                    break;
            }
        }
    }
}
