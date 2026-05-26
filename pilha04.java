package lista_exercicios_pilha;

import java.util.Scanner;
import java.util.Stack;

public class pilha04 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Stack<String> pilhaPaginas = inicializarPilha();
        int opcao;

        do {
            System.out.println("1 - Visitar pagina");
            System.out.println("2 - Voltar pagina");
            System.out.println("3 - Consultar pagina atual");
            System.out.println("4 - Sair");
            System.out.println("Escolha uma opcao:");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Digite a pagina visitada:");
                    String pagina = entrada.nextLine();
                    push(pilhaPaginas, pagina);
                    System.out.println("Pagina adicionada ao historico.");
                    break;
                case 2:
                    String paginaRemovida = pop(pilhaPaginas);
                    if (paginaRemovida == null) {
                        System.out.println("O historico esta vazio.");
                    } else {
                        System.out.println("Pagina removida: " + paginaRemovida);
                    }
                    break;
                case 3:
                    if (pilhaPaginas.empty()) {
                        System.out.println("O historico esta vazio.");
                    } else {
                        System.out.println("Pagina atual: " + pilhaPaginas.peek());
                    }
                    break;
                case 4:
                    System.out.println("Encerrando o programa.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
                    break;
            }
        } while (opcao != 4);

        entrada.close();
    }

    public static Stack<String> inicializarPilha() {
        return new Stack<String>();
    }

    public static void push(Stack<String> pilha, String pagina) {
        pilha.push(pagina);
    }

    public static String pop(Stack<String> pilha) {
        if (pilha.empty()) {
            return null;
        }

        return pilha.pop();
    }
}
