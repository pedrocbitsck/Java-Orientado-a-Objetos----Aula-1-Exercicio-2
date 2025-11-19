package Exercicio2;


public class ContaBancaria {
    
    String numeroConta;
    double saldo;
    String titular;
    
    void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }
    
    void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente ou valor inválido.");
        }
    }
}
