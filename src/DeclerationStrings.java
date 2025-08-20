import java.util.Scanner;

public class DeclerationStrings {
    public static void main(String[] args) {
        String name = "Ibraheem";
        Scanner input = new Scanner(System.in);

        // Using next()
        System.out.print("Enter any string: ");
        String str = input.next();
        System.out.println(str);

        // Clear the leftover newline before using nextLine()
        input.nextLine();

        // Using nextLine()
        System.out.print("Enter another string: ");
        String str2 = input.nextLine();
        System.out.println(str2);

        input.close();
    }
}
