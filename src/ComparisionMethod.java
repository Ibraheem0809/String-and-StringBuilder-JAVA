// in JAVA Strings are object
// strings are immutable in java
import java.util.Scanner;

public class ComparisionMethod {
    public static void main(String[] args) {
        // compareTo : there are many cases in which (==) is fail so compareTo developed
        // method compareTo checks 3 cases
        // 1. str1 > str2 : +ve value
        // 2. str1 == str2 : 0
        // 3. str1 < str2 : -ve value

        Scanner input = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String name1 = input.nextLine();
        System.out.print("Enter second string to compare: ");
        String name2 = input.nextLine();

        if(name1.compareTo(name2) > 0){
            System.out.println(name1+" is greater than "+name2);
        } else if (name1.compareTo(name2) < 0) {
            System.out.println(name2+" is greater than "+name1);
        }else {
            System.out.println(name1+" is equal to "+name2);
        }
    }
}
