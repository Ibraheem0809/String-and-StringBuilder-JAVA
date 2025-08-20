import java.util.Scanner;

public class SomeMethodsOfString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first name: ");
        String firstName = input.nextLine();
        System.out.print("Enter last name: ");
        String lastName = input.nextLine();

        // Concetination
        String fullName = firstName +" "+ lastName;
        System.out.println("Full Name: "+fullName);

        // Length of String
        int length = fullName.length();
        System.out.println("Length of Name: "+length);

        // charAt()
        for (int i = 0; i < fullName.length(); i++) {
            System.out.println(fullName.charAt(i));
        }

        // substring()
        //syntax : substring(starting index, ending index
        String sen = "My name is Ibraheem Siddiqui";
        String name = sen.substring(11,19);
        System.out.println(name);

    }
}
