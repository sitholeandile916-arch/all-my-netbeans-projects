/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ice_activity_4;
import java.util.Scanner;
/**
 *
 * @author sitho
 */
public class ICE_Activity_4 {

  public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter the height of the pyramid: ");
        int height = input.nextInt();


        for (int i = 1; i <= height; i++) {
            

            for (int j = 1; j <= height - i; j++) {
                System.out.print(" ");
            }

            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

  
            System.out.println();
        }
        
        input.close();
    }
    
}
