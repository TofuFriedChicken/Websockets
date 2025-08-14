public class HelloArgs { 
    public static void main(String[] args) { 
        for (int i = 0; i < args.length; i++) { 
            System.out.println(args[i]); 
        } 
        if (args[0].equals("0")) 
            System.out.println("Der erste Parameter ist: " + args[0]); 
        else if (args[0].equals("1")) 
            System.out.println("Hallo Welt!"); 
        else 
            System.out.println("Der Parameter ist nicht erlaubt!"); 
    } 
} 