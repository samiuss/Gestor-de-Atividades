import java.util.Scanner;
import java.util.ArrayList;

public class App {

    final static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<String> tarefas = new ArrayList<>();

        do {

            menu();

        } while (selecao(tarefas) != 0);

    }

    public static void menu() {

        System.out.println();
        System.out.println("                    GERENCIADOR DE TAREFAS                ");
        System.out.println("                       · · ─ ·𖥸· ─ · ·                 ");
        System.out.println();
        System.out.println("Por gentileza, eleja uma das alternativas elencadas a seguir:");
        System.out.println();
        System.out.println("1 | Arrolar Tarefas");
        System.out.println("2 | Introduzir Tarefa");
        System.out.println("3 | Alegar Conclusão");
        System.out.println("4 | Extirpar Tarefa");
        System.out.println();

    }

    public static int selecao(ArrayList<String> tarefas) {

        int selecao = sc.nextInt();

        switch (selecao) {
            case 1:
                arrolarTarefas();
                break;
            case 2: 
                introduzirTarefa();
                break;
            case 3:
                alegarConclusão();
                break;
            case 4:
                extirparTarefa();
                break;
            default:
                System.out.println("Por obséquio, selecione apenas uma das alternativas a ti apresentadas.");
                break;

        }

        return selecao;

    }

    public static void arrolarTarefas() {}

    public static void introduzirTarefa() {}

    public static void alegarConclusão() {}

    public static void extirparTarefa() {}

}