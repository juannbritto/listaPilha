package lista_exercicios_pilha;

import java.util.Scanner;
import java.util.Stack;

public class pilha01 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Stack<String> pilhaLivros = new Stack<String>();
        int opcao;

        do {
            System.out.println("1 - Inserir na Pilha");
            System.out.println("2 - Consultar na Pilha");
            System.out.println("3 - Remover na Pilha");
            System.out.println("4 - Esvaziar na Pilha");
            System.out.println("5 - Sair");
            System.out.println("Escolha uma opcao:");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o nome do livro:");
                    String livro = entrada.nextLine();
                    pilhaLivros.push(livro);
                    System.out.println("Livro inserido na pilha.");
                    break;
                case 2:
                    if (pilhaLivros.empty()) {
                        System.out.println("A pilha esta vazia.");
                    } else {
                        System.out.println("Topo da pilha: " + pilhaLivros.peek());
                        System.out.println("Livros na pilha: " + pilhaLivros);
                    }
                    break;
                case 3:
                    if (pilhaLivros.empty()) {
                        System.out.println("A pilha esta vazia.");
                    } else {
                        System.out.println("Livro removido: " + pilhaLivros.pop());
                    }
                    break;
                case 4:
                    pilhaLivros.clear();
                    System.out.println("Pilha esvaziada.");
                    break;
                case 5:
                    System.out.println("Encerrando o programa.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
                    break;
            }
        } while (opcao != 5);

        entrada.close();
    }
}
