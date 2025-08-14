import java.io.IOException; 

  public class SimpleIn {
  
    public static void main(String args[]) 
	throws java.io.IOException {
      int charRead;
	  charRead = System.in.read();
      while ( charRead  != 120) {//bricht bei "x" ab
          System.out.write((char) charRead);
		  charRead = System.in.read();
	  }	  
    }
  }