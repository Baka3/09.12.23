import java.net.SocketPermission;
import java.util.ArrayList;
import java.util.Scanner;

public class Pr_1  {

    public static void main (String[] args) {
       /*  ArrayList<String> Massiv = new ArrayList<>();
        Massiv.add("j");
        Massiv.add("a");
        Massiv.add("v");
        Massiv.add("a");
        Massiv.add("!");
        //for(Integer num; Massiv.get(0); num++){
 
        //System.out.println("Element: " + Massiv.get(0));
       // }
       for(String i: Massiv)
       System.out.print(i + "\t");
       funktion("\nI have importante qustion: ");
       funktion("-???");
       String variable = "-You are lox?";
       funktion(variable+5);
       funktion(variable);
        } 
        public static void funktion(String variabel) {
            System.out.println(variabel);
            System.out.println("YEAAA!!!");

        } */
        Scanner scann = new Scanner(System.in);
        sum( scann.nextInt(), scann.nextInt());
    }
    public static void sum (int a, int b) {
        int res = a + b;
        System.out.println(res); 
        
    }
    }