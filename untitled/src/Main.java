
import org.jetbrains.annotations.NotNull;

import java.util.Enumeration;
import java.util.Random;
import java.util.Scanner;



public class Main {
    public static void main(@NotNull String[] args) {

        Scanner scanner = new Scanner(System.in);

     System.out.println("Digite dois valores:  ");
     int a = scanner.nextInt();
     int b = scanner.nextInt();

     System.out.println("Qual opçao vc quer usar +, -, / ou *");
     String op = scanner.next();
     if (op.equals("+")){
         int soma = a + b;
         System.out.println(soma);
     } else if (op.equals("-")) {
         int subt = a - b;
         System.out.println(subt);

     } else if (op.equals("/")) {
         int div = a / b;
         System.out.println(div);

     } else if (op.equals("*")) {
         int x = a*b;
         System.out.println(x);

     }else {
         System.out.println("invalida");
     }


    }


}





