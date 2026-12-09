import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;
public class Solution {
    public static void main(String[] args)
    {
        Scanner sc  = new Scanner(System.in);
        int N = sc.nextInt();
        if(N%2!=0)
        {
            System.out.println("Weird");
        }
        if(N>=2 && N<=5)
        {
            if(N%2==0)
               System.out.println("Not Weird");
        }
        if(N>=6 && N<=20)
        {
            if(N%2==0)
               System.out.println("Weird");
        }
        if(N>20)
        {
            if(N%2==0)
               System.out.println("Not Weird");
        }
        sc.close();
    }
}
