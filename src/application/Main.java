package application;

import entities.Carro;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- LINHA DE MONTAGEM ---");
        System.out.print("Digite a Marca: ");
        String marca = sc.nextLine();
        System.out.print("Digite o Modelo: ");
        String modelo = sc.nextLine();
        System.out.print("Digite a Cor: ");
        String cor = sc.nextLine();

        Carro meuCarro = new Carro(marca, modelo, cor);

        System.out.println("\nCarro fabricado com sucesso!");
        System.out.println("Resumo: " + meuCarro.getMarca() + " " + meuCarro.getModelo() + " cor " + meuCarro.getCor());

        meuCarro.acelerar(50);
        meuCarro.ligar();
        meuCarro.acelerar(50);

        System.out.println("\nO dono decidiu pintar o carro...");
        System.out.print("Digite a nova cor: ");
        String novaCor = sc.next();
        meuCarro.setCor(novaCor);

        System.out.println("Nova cor confirmada: " + meuCarro.getCor());

        sc.close();
    }
}