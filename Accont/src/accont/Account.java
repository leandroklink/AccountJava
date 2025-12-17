/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package accont;

/**
 *
 * @author Leandro
 */
public class Account {
    private double balance; // variavel de instância que armazena o saldo
    
    //construtor
    public Account ( double initialBalance ){
        //valida que o initialBalance é maior que 0.0
        //se não, o saldo ;e inicializado como o valor padrao 0.0
        if (initialBalance > 0.0)
            balance = initialBalance;
    }
    // adiciona uma quantia a conta
    public void credit( double amount ){
        balance = balance + amount;
    }
    
    //retorna o saldo da conta
    public double getBalance(){
        return balance; // fornece o valor do saldo
    }
}
