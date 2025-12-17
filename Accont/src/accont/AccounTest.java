/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package accont;
import java.util.Scanner;


public class AccounTest {
    public static void main (String[] args){
        Account account1 = new Account (50.00);
        Account account2 = new Account (-7.53);
        
        System.out.printf("Account1 balance: $%.2f \n", account1.getBalance());
        System.out.printf("Account2 balance: $%.2f \n", account2.getBalance());
        
        Scanner input = new Scanner( System.in);
        double depositAmount; //quantia de depósito lida a partir do uisuário
        
        System.out.print("Enter deposit amound for account1: ");
        depositAmount = input.nextDouble();
        System.out.printf("\nadding %.2f to account1 balance\n\n", depositAmount);
        account1.credit( depositAmount );
        
        //exibindo saldos
        System.out.printf("Account1 balance: $%.2f \n", account1.getBalance());
        System.out.printf("Account2 balance: $%.2f \n", account2.getBalance());


        System.out.print("Enter deposit amound for account2: ");
        depositAmount = input.nextDouble();
        System.out.printf("\nadding %.2f to account1 balance\n\n", depositAmount);
        account2.credit( depositAmount );        
        
                
        //exibindo saldos
        System.out.printf("Account1 balance: $%.2f \n", account1.getBalance());
        System.out.printf("Account2 balance: $%.2f \n", account2.getBalance());
    }
            
    
        
}
