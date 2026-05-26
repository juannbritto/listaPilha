package lista_exercicios_pilha;

import java.util.Scanner;
import java.util.Stack;

public class pilha03 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Stack<String> pilhaTarefas = new Stack<String>();
        int opcao;

        do {
            System.out.println("1 - Inserir tarefa na pilha");
            System.out.println("2 - Obter a proxima tarefa da pilha");
            System.out.println("3 - Sair");
            System.out.println("Escolha uma opcao:");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Digite a tarefa:");
                    String tarefa = entrada.nextLine();
                    pilhaTarefas.push(tarefa);
                    System.out.println("Tarefa inserida.");
                    break;
                case 2:
                    if (pilhaTarefas.empty()) {
                        System.out.println("Nao existem tarefas na pilha.");
                    } else {
                        System.out.println("Proxima tarefa: " + pilhaTarefas.pop());
                    }
                    break;
                case 3:
                    System.out.println("Encerrando o programa.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
                    break;
            }
        } while (opcao != 3);

        entrada.close();
    }
}
