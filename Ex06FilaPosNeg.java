import java.util.*;

public class Ex06FilaPosNeg {
    public static void main(String[] args) {
        Queue<Integer> fila = new LinkedList<>();
        Stack<Integer> pilha = new Stack<>();
        Random r = new Random();

        for (int i = 0; i < 2000; i++) fila.add(r.nextInt(2001) - 1000);

        while (!fila.isEmpty()) {
            int num = fila.peek();
            if (num > 0) {
                pilha.push(fila.poll());
            } else if (num < 0) {
                fila.poll();
                if (!pilha.isEmpty())
                    System.out.println("Desempilhado: " + pilha.pop());
            } else fila.poll();
        }
    }
}
