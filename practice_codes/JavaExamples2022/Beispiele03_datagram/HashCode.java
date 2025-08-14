//https://www.tutorialspoint.com/java/java_string_hashcode.htm

import java.io.*;
public class HashCode {

   public static void main(String args[]) {
      String Str = new String(args[0]);
      System.out.println("Hashcode for Str :" + Str.hashCode() );
   }
}