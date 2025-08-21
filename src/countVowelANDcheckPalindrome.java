import java.util.Scanner;

// Solving problem of countVowel and checkPalindrome using method indexOf() equalsIgnoreCase() toString()

public class countVowelANDcheckPalindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your String: ");
        String sen = input.nextLine();
        StringBuilder str = new StringBuilder(sen);

        // Counting vowel
        int vowel = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if("aeiouAEIOU".indexOf(ch) != -1){
                vowel++;
            }
        }
        System.out.print("No. of vowel: "+vowel);

        // Reversing String
        StringBuilder rev = new StringBuilder(sen);
        for (int i = 0; i < rev.length() - 1; i++) {
            int front = i;
            int back = rev.length()-1-i;

            char frontChar = rev.charAt(front);
            char backChar = rev.charAt(back);

            rev.setCharAt(front,backChar);
            rev.setCharAt(back,frontChar);
        }
        System.out.print("\nReversed String: "+rev);

        // Check Palindrome
        if(sen.equalsIgnoreCase(rev.toString())){
            System.out.println("\nEntered String is Palindrome");
        }else{
            System.out.println("\nEntered String is NOT Palindrome");
        }
    }
}