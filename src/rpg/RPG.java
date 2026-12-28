package rpg;

import java.util.Scanner;

public class RPG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("       BEM-VINDO AO RPG");
        System.out.println("=================================");
        System.out.println();
        System.out.println("Selecione uma classe:");
        System.out.println("[F] Mestre do Fogo");
        System.out.println("[C] Chefe das Coins");
        System.out.println("[V] Guerreiro do Void");
        System.out.println("[A] Arqueiro");
        System.out.println("[P] Paladino");
        System.out.print("\nSua escolha: ");

        char opcao = Character.toUpperCase(sc.next().charAt(0));
        System.out.println();

        if (opcao == 'F') {
            MestreDoFogo mago = new MestreDoFogo();
            mago.status();
            mago.bolaDeFogo();
        } else if (opcao == 'C') {
            ChefeDasCoins chefe = new ChefeDasCoins();
            chefe.status();
            chefe.rouboDeMoeda();
            chefe.ataqueEconomico();
        } else if (opcao == 'V') {
            GuerreiroDoVoid voidGuerreiro = new GuerreiroDoVoid();
            voidGuerreiro.status();
            voidGuerreiro.corteDoVoid();
        } else if (opcao == 'A') {
            Arqueiro arqueiro = new Arqueiro();
            arqueiro.status();
            arqueiro.tiroCerto();
        } else if (opcao == 'P') {
            Paladino paladino = new Paladino();
            paladino.status();
            paladino.luzCurativa();
        } else {
            System.out.println("Opção inválida!");
        }

        System.out.println("\n=================================");
        System.out.println("         Fim da demo");
        System.out.println("=================================");

        sc.close();
    }
}
