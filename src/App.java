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
        System.out.println("                     GESTOR DE ATIVIDADES                ");
        System.out.println("                       · · ─ ·𖥸· ─ · ·                 ");
        System.out.println();
        System.out.println("Por gentileza, eleja uma das alternativas elencadas a seguir:");
        System.out.println();
        System.out.println("1 ¦ Elencar Atividades");
        System.out.println("2 ¦ Registrar Nova Atividade");
        System.out.println("3 ¦ Assinalar Como Finalizada");
        System.out.println("4 ¦ Suprimir Atividade");
        System.out.println();

    }

    public static int selecao(ArrayList<String> tarefas) {

        int selecao = sc.nextInt();
        System.out.println("﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌");

        switch (selecao) {
            case 1:
                elencarAtividades(tarefas);
                break;
            case 2:
                registrarAtividade(tarefas);
                break;
            case 3:
                assinalarFinalizada(tarefas);
                break;
            case 4:
                suprimirAtividade(tarefas);
                break;
            default:
                break;

        }

        return selecao;

    }

    public static void elencarAtividades(ArrayList<String> tarefas) {

        if (tarefas.isEmpty() == true) {

            System.out.println("⤷ Inexistem encargos registrados até a presente ocasião.");
            System.out.println();

            try {

                Thread.sleep(2000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        } else {

            for (int i = 0; i < tarefas.size(); i++) {

                System.out.println((i + 1) + " ¦ " + tarefas.get(i));
                System.out.println();

            }

            try {

                Thread.sleep(5000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        }

    }

    public static void registrarAtividade(ArrayList<String> tarefas) {

        System.out.println("Digne-se a conferir uma denominação ao encargo em apreço:");
        System.out.println();

        sc.nextLine();
        tarefas.add(sc.nextLine() + " ¦ Estado: Não Finalizada");
        System.out.println("﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌");
        System.out.println("⤷ Tarefa Registrada com Sucesso!");

        try {

            Thread.sleep(2000);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }

    }

    public static void assinalarFinalizada(ArrayList<String> tarefas) {

        if (tarefas.isEmpty() == true) {

            System.out.println("⤷ Inexistem encargos registrados até a presente ocasião.");

            try {

                Thread.sleep(2000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        } else {

            System.out.println("Digne-se a assinalar o encargo cuja conclusão deseja atestar:");
            System.out.println();

            elencarAtividades(tarefas);

            int concluir = (sc.nextInt() - 1);
            System.out.println("﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌");

            for (int i = 0; i < tarefas.size(); i++) {

                if (concluir == i) {

                    tarefas.set(i, tarefas.get(i).replace("Não Finalizada", "Finalizada"));
                    System.out.println("⤷ Conclusão do encargo devidamente atestada com pleno êxito.");
                    System.out.println();

                }

            }

            try {

                Thread.sleep(4000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        }

    }

    public static void suprimirAtividade(ArrayList<String> tarefas) {

        if (tarefas.isEmpty() == true) {

            System.out.println("⤷ Inexistem encargos registrados até a presente ocasião.");

            try {

                Thread.sleep(2000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        } else {

            System.out.println("Por gentileza, eleja a atividade a ser suprimida:");
            System.out.println();

            elencarAtividades(tarefas);

            int suprimir = sc.nextInt();
            System.out.println("﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌");

            tarefas.remove((suprimir - 1));

            System.out.println("⤷ Atividade devidamente suprimida com êxito.");

            try {

                Thread.sleep(3000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        }

    }

}