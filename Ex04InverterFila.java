import java.util.*;

public class Ex04InverterFila {
    public static void main(String[] args) {
        Queue<Integer> fila = new LinkedList<>();
        Random r = new Random();

        for (int i = 0; i < 10; i++) fila.add(r.nextInt(100));

        System.out.println("Fila original: " + fila);

        Stack<Integer> pilha = new Stack<>();
        while (!fila.isEmpty()) pilha.push(fila.poll());
        while (!pilha.isEmpty()) fila.add(pilha.pop());

        System.out.println("Fila invertida: " + fila);
    }
}

