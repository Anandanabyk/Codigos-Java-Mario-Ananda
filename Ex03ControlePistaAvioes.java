import java.util.*;

class Aviao {
    String nome;
    int id;
    Aviao(String nome, int id) {
        this.nome = nome;
        this.id = id;
    }
}

public class Ex03ControlePistaAvioes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Aviao> fila = new LinkedList<>();

        int opcao;
        do {
            System.out.println("\n1 - Listar número de aviões na fila");
            System.out.println("2 - Autorizar decolagem");
            System.out.println("3 - Adicionar avião à fila");
            System.out.println("4 - Listar todos aviões");
            System.out.println("5 - Mostrar primeiro avião");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Há " + fila.size() + " aviões na fila.");
                    break;
                case 2:
                    if (!fila.isEmpty()) {
                        Aviao a = fila.poll();
                        System.out.println("Avião " + a.nome + " (ID " + a.id + ") decolou!");
                    } else System.out.println("Fila vazia.");
                    break;
                case 3:
                    System.out.print("Nome do avião: ");
                    String nome = sc.nextLine();
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    fila.add(new Aviao(nome, id));
                    break;
                case 4:
                    for (Aviao av : fila)
                        System.out.println(av.nome + " (ID: " + av.id + ")");
                    break;
                case 5:
                    if (!fila.isEmpty()) {
                        Aviao av = fila.peek();
                        System.out.println("Primeiro avião: " + av.nome + " (ID: " + av.id + ")");
                    } else System.out.println("Fila vazia.");
                    break;
            }
        } while (opcao != 0);

        sc.close();
    }
}
