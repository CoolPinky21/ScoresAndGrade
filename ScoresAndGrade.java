/*
  Ashley Palmer
   June 2025
   Chapter 3
*/
import java.util.*;
public class ScoresAndGrade{
   static Scanner scanner = new Scanner (System.in);
   public static void main(String[] args){
      //get the test scores
      System.out.print("Give me the first test Score: ");
      double score1 = scanner.nextFloat();
      System.out.print("Give me the second test Score: ");
      double score2 = scanner.nextFloat();
      System.out.print("Give me the third test Score: ");
      double score3 = scanner.nextFloat();
      double average = (score1 + score2 + score3)/3;
      System.out.println("The average score is: " + average);
      //decide grade based on average
      if (average > 89)
         System.out.print("Grade A");
      else if (average > 79)
         System.out.print("Grade B");
      else if (average > 69)
         System.out.print("Grade C");
      else if (average > 59)
         System.out.print("Grade D");
      else
         System.out.print("Grade F");
      scanner.close();
   }
}