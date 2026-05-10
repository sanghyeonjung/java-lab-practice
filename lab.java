package lab8;

import java.util.Scanner;

class OutOfRangeException extends Exception{
   public OutOfRangeException() {
      super("OutOfRangeException");
   }
}

class AddZeroException extends Exception{
   public AddZeroException() {
      super("AddZeroException");
   }
}

class SubtractZeroException extends Exception{
   public SubtractZeroException() {
      super("SubtractZeroException");
   }
}
public class SimpleCalculator {

   public static void main(String[] args) {
      // TODO Auto-generated method stub
      Scanner sc = new Scanner(System.in);
      String s = sc.next().trim();
      sc.close();
      try {
         calculate(s);
      }
      catch(AddZeroException | SubtractZeroException e)    {
         System.out.println(e.getMessage());
      }
      catch(OutOfRangeException e) {
         System.out.println(e.getMessage());
      }
      catch(Exception e) {
         System.out.println("Invalid input");
      }
      
   }
   
   public static void calculate(String input)
   throws OutOfRangeException,AddZeroException,SubtractZeroException  {
      int opIdx = -1;
      char op = ' ';
      for(int i=0; i<input.length(); i++) {
         char c = input.charAt(i);
         if(c == '+' || c=='-') {
            opIdx = i;
            op = c;
            break;
         }
      }
      int a = Integer.parseInt(input.substring(0,opIdx));
      int b = Integer.parseInt(input.substring(opIdx+1));
      int result = 0;
      boolean inputOutOfRange = (a<0 || a>1000 || b<0 || b>1000);
      if(op == '+') {
         if(a==0 || b==0) {
            throw new AddZeroException();
         }
         if(inputOutOfRange) {
            throw new OutOfRangeException();
         }
         result = a+b;
         if(result<0 || result>1000) {
            throw new OutOfRangeException();
         }
      }
      else if(op=='-') {
         if(a==0 || b==0) {
            throw new SubtractZeroException();
         }
         if(inputOutOfRange) {
            throw new OutOfRangeException();
         }
         result = a-b;
         if(result<0 || result>1000) {
            throw new OutOfRangeException();
         }
      }
      System.out.println(result);
      
   }
   
   

}