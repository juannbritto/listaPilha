package lista_exercicios_pilha;

import java.util.Scanner;
import java.util.Stack;

public class pilha02 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite uma frase:");
        String frase = entrada.nextLine();

        if (ehPalindromo(frase)) {
            System.out.println("A string e um palindromo.");
        } else {
            System.out.println("A string nao e um palindromo.");
        }

        entrada.close();
    }

    public static boolean ehPalindromo(String texto) {
        Stack<Character> pilha = new Stack<Character>();
        String textoTratado = "";

        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);

            if (Character.isLetterOrDigit(caractere)) {
                textoTratado += Character.toLowerCase(caractere);
                pilha.push(Character.toLowerCase(caractere));
            }
        }

        for (int i = 0; i < textoTratado.length(); i++) {
            if (textoTratado.charAt(i) != pilha.pop()) {
                return false;
            }
        }

        return true;
    }
}
