package app;


import java.util.Scanner;


import model.Pet;
import util.Validacoes;


public class TesteAcessoMenu {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pet pet = new Pet("Teste", 20);
        int opcao;


        do {


            imprimirMenu();
           
            opcao = recebeOp(scanner);


            switch (opcao) {
                case 1:
                    System.out.println(pet.toString());
                    break;
                case 2:
                    alterarNome(pet, scanner);
                    break;
                case 3:
                    alterarIdade(pet, scanner);
                    break;
                case 4:
                    pet.saudacao();
                    break;
                case 5:
                    alterarPeso(pet, scanner);
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);


        scanner.close();
    }


    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Acesso ===");
        System.out.println("1. Mostrar dados do pet");
        System.out.println("2. Alterar nome");
        System.out.println("3. Alterar idade");
        System.out.println("4. Mostrar raça");
        System.out.println("5. Alterar CPF do dono");
        System.out.println("6. Alterar peso");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }


    public static int recebeOp(Scanner scanner){
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um número válido!");
            opcao = -1;
        }
        return opcao;
    }


    public static void alterarNome(Pet pet, Scanner scanner) {
        System.out.print("Digite o novo nome: ");
        String novoNome = scanner.nextLine();
        if (Validacoes.nomeValido(novoNome)) {
            pet.setNome(novoNome);
            System.out.println("Nome alterado com sucesso!");
        } else {
            System.out.println(Validacoes.mensagemErroNome(novoNome));
        }
    }


    public static void alterarIdade(Pet pet, Scanner scanner) {
        System.out.print("Digite a nova idade: ");
        try {
            int novaIdade = Integer.parseInt(scanner.nextLine());
            if (Validacoes.idadeValida(novaIdade)) {
                pet.setIdade(novaIdade);
                System.out.println("Idade alterada com sucesso!");
            } else {
                System.out.println(Validacoes.mensagemErroIdade(novaIdade));
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um número inteiro válido!");
        }
    }


    public static void alterarPeso(Pet pet, Scanner scanner) {
        System.out.print("Digite o novo peso, (ex: 3kg): ");
        try {
            double novaAltura = Double.parseDouble(scanner.nextLine());
            if (Validacoes.pesoValida(novaPeso)) {
                pet.setPeso(novaPeso);
                System.out.println("Peso alterado com sucesso!");
            } else {
                System.out.println(Validacoes.mensagemErroAltura(novaPeso));
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um número válido para o novo peso!");
        }
    }


}
