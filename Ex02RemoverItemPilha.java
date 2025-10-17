import java.util.*;

public class Ex02RemoverItemPilha {
    public static void main(String[] args) {
        Stack<Integer> pilha = new Stack<>();
        pilha.addAll(Arrays.asList(1, 2, 3, 4, 5));

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o item a remover: ");
        int chave = sc.nextInt();

        Stack<Integer> aux = new Stack<>();

        while (!pilha.isEmpty()) {
            int topo = pilha.pop();
            if (topo != chave) aux.push(topo);
        }

        while (!aux.isEmpty()) {
            pilha.push(aux.pop());
        }

        System.out.println("Pilha após remoção: " + pilha);
        sc.close();
    }
}
