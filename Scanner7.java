package Lessons.ScannerClass;

import java.util.*;

public class Scanner7
{
    public static void main(String[]args)
    {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter an integer, a double, a boolean and a String");
        int i=scanner.nextInt();
        double d=scanner.nextDouble();
        boolean b=scanner.nextBoolean();
        scanner.nextLine(); // This will remove enter-button from the buffer
        String s=scanner.nextLine();
        System.out.println(i);
        System.out.println(d);
        System.out.println(b);
        System.out.println(s);
    }
}

