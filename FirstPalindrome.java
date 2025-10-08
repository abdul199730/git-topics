import java.util.Arrays;
import java.util.List;

public class FirstPalindrome {

public static void main(String[] args) {
 List<String> words = Arrays.asList("hello", "level", "world", "radar");

 String firstPalindrome = words.stream()
 .filter(w -> new StringBuilder(w).reverse().toString().equals(w))
 .findFirst()
 .orElse("No palindrome found");

 System.out.println("First Palindrome then break: " + firstPalindrome);
  System.out.println(firstPalindrome);
   System.out.println("login and logout here");
   System.out.println("please follow");


 
}
}
