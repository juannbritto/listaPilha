package lista_exercicios_pilha;

import java.util.Scanner;
import java.util.Stack;

public class pilha06 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Stack<String> pilhaPassos = criarPilha();
        int opcao;

        do {
            System.out.println("1 - Adicionar passo da tarefa");
            System.out.println("2 - Remover passo concluido");
            System.out.println("3 - Listar passos");
            System.out.println("4 - Sair");
            System.out.println("Escolha uma opcao:");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o passo da tarefa:");
                    String passo = entrada.nextLine();
                    adicionarTarefa(pilhaPassos, passo);
                    System.out.println("Passo adicionado.");
                    break;
                case 2:
                    String passoRemovido = removerTarefa(pilhaPassos);
                    if (passoRemovido == null) {
                        System.out.println("A pilha esta vazia. A tarefa foi concluida.");
                    } else {
                        System.out.println("Passo concluido: " + passoRemovido);

                        if (pilhaPassos.empty()) {
                            System.out.println("A tarefa foi concluida.");
                        }
                    }
                    break;
                case 3:
                    System.out.println("Passos da tarefa: " + pilhaPassos);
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

    public static Stack<String> criarPilha() {
        return new Stack<String>();
    }

    public static void adicionarTarefa(Stack<String> pilha, String tarefa) {
        pilha.push(tarefa);
    }

    public static String removerTarefa(Stack<String> pilha) {
        if (pilha.empty()) {
            return null;
        }

        return pilha.pop();
    }
}
