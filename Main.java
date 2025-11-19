package Exercicio2;

public class Main {
    public static void main(String[] args) {
      ContaBancaria conta = new ContaBancaria();
        conta.numeroConta = "12345-6";
        conta.titular = "Pedro";
        conta.saldo = 0;

        conta.depositar(500);
        conta.sacar(100);

        System.out.println("Titular: " + conta.titular);
        System.out.println("Número: " + conta.numeroConta);
        System.out.println("Saldo da conta: " + conta.saldo);
    }
}