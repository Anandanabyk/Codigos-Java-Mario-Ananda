import java.util.*;

public class Ex01PilhaPalindromo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Character> pilha = new Stack<>();

        System.out.print("Digite uma sequência de caracteres: ");
        String texto = sc.nextLine();

        for (char c : texto.toCharArray()) {
            pilha.push(c);
        }

        StringBuilder invertido = new StringBuilder();
        while (!pilha.isEmpty()) {
            invertido.append(pilha.pop());
        }

        System.out.println("Texto invertido: " + invertido);

        String limpo = texto.replaceAll("[ .]", "").toLowerCase();
        String limpoInvertido = new StringBuilder(limpo).reverse().toString();

        if (limpo.equals(limpoInvertido)) {
            System.out.println("É um palíndromo!");
        } else {
            System.out.println("Não é um palíndromo.");
        }

        sc.close();
    }
}
