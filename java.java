package com.mycompany.codetraitim;

/**
 *
 * @author Admin
 */
public class CodeTraiTim {

    public static void main(String[] args) {
        int n = 6;
        // Phần trên trái tim 
        for (int i = n / 2; i <= n; i += 3) {
            for (int j = 1; j < n - i; j += 1)
                System.out.print("");
            for (int j = 1; j <= i; j++)
                System.out.print("#");
            for (int j = 1; j <= n - i; j++)
                System.out.print(" ");
            for (int j = 1; j <= i; j++)
                System.out.print("#");
            System.out.println();
        }
         // Phần dưới trái tim
         for (int i = n; i >= 1; i --) {
             for (int j = i; j < n; j++)
                 System.out.print("");
             for (int j =1; j <= (i * 2 - 1); j ++)
                 System.out.print("#");
             System.out.println();
         }
         // in ra chữ " I Love U "
         System.out.println("I Love U"); {
         
         }
    }
}
         