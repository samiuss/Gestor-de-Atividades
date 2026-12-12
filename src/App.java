import java.util.Scanner;
import java.util.ArrayList;
import java.time.*;

public class App {

    final static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Cria a lista que vai ser utilizada para realizar operações
        ArrayList<String> tarefas = new ArrayList<>();
        ArrayList<StringBuilder> estadoTarefas = new ArrayList<>();

        estadoTarefas.add(new StringBuilder("Não Concluída"));

        // Loop que retorna o programa ao menu após realizar uma operação
        do {

            menu();

        } while (selecao(tarefas, estadoTarefas) != 0);

    }

    // Método que imprime o nome da aplicação e de suas operações disponíveis
    public static void menu() {

        System.out.println();
        System.out.println("                     GESTOR DE ATIVIDADES                ");
        System.out.println("                       · · ─ ·𖥸· ─ · ·                 ");
        System.out.println();

        if (LocalTime.now().getHour() > 5 && LocalTime.now().getHour() < 12) {

            System.out.printf("Bom dia 🥐, ");

        } else if (LocalTime.now().getHour() > 12 && LocalTime.now().getHour() < 19) {

            System.out.printf("Boa Tarde 🍹, ");

        } else {

            System.out.printf("Boa Noite 🌙, ");

        }

        System.out.println("selecione uma das opções abaixo:");
        System.out.println();
        System.out.println("1 ¦ Listar Atividades");
        System.out.println("2 ¦ Registrar Nova Atividade");
        System.out.println("3 ¦ Des/Marcar Como Concluída");
        System.out.println("4 ¦ Excluir Atividade");
        System.out.println("5 ¦ Encerrar Sessão");
        System.out.println();

    }

    // Método que lê a entrada fornecida pelo usuário e executa a operação
    // correspondente
    public static int selecao(ArrayList<String> tarefas, ArrayList<StringBuilder> estadoTarefas) {

        int selecao = sc.nextInt();
        System.out.println("﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌");

        switch (selecao) {
            case 1:
                elencarAtividades(tarefas, estadoTarefas);
                break;
            case 2:
                registrarAtividade(tarefas, estadoTarefas);
                break;
            case 3:
                assinalarFinalizada(tarefas, estadoTarefas);
                break;
            case 4:
                suprimirAtividade(tarefas, estadoTarefas);
                break;
            case 5:

                if (encerrarSessao() == true) {

                    System.out.println("Sessão Encerrada.");

                    try {

                        Thread.sleep(1000);

                    } catch (InterruptedException e) {

                        Thread.currentThread().interrupt();

                    }

                    selecao -= 5;
                    break;

                } else {

                    break;

                }

            default:

                break;

        }

        // Retorna a entrada para o while no main; define se o programa termina ou
        // continua
        return selecao;

    }

    // Método que lista as atividades registradas, com seu "id" e estado de
    // conclusão
    public static void elencarAtividades(ArrayList<String> tarefas, ArrayList<StringBuilder> estadoTarefas) {

        if (tarefas.isEmpty() == true) {

            System.out.println("⤷ Não existem atividades registradas no momento.");
            System.out.println();

            try {

                Thread.sleep(2000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        } else {

            for (int i = 0; i < tarefas.size(); i++) {

                System.out.println((i + 1) + " ¦ " + tarefas.get(i) + " ¦ Estado: " + estadoTarefas.get(i + 1));
                System.out.println();

            }

            try {

                Thread.sleep(5000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        }

    }

    // Método que registra uma atividade em formato String no ArrayList 'tarefas';
    // Define o 'estado' como 'não finalizado'
    public static void registrarAtividade(ArrayList<String> tarefas, ArrayList<StringBuilder> estadoTarefas) {

        System.out.println("Digite um nome para a nova atividade:");
        System.out.println();

        sc.nextLine();
        tarefas.add(sc.nextLine());
        estadoTarefas.add(new StringBuilder("Não Concluída"));
        System.out.println("﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌");
        System.out.println("⤷ Atividade Registrada com Sucesso!");

        try {

            Thread.sleep(2000);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }

    }

    // Método que de acordo com o id de atividade fornecido pelo usuário, muda o
    // estado dessa mesma atividade para 'finalizado'
    public static void assinalarFinalizada(ArrayList<String> tarefas, ArrayList<StringBuilder> estadoTarefas) {

        if (tarefas.isEmpty() == true) {

            System.out.println("⤷ Não existem atividades registradas no momento.");

            try {

                Thread.sleep(2000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        } else {

            System.out.println("Selecione a atividade que deseja des/marcar como concluída:");
            System.out.println();

            elencarAtividades(tarefas, estadoTarefas);

            int concluir = (sc.nextInt());
            System.out.println("﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌");

            if (estadoTarefas.get(concluir).toString().equals(estadoTarefas.get(0).toString())) {

                estadoTarefas.set(concluir, estadoTarefas.get(concluir).delete(0, 4));
                System.out.println("⤷ Atividade marcada como 'Concluída'.");
                System.out.println();

            } else {
                
                estadoTarefas.set(concluir, estadoTarefas.get(concluir).insert(0, "Não "));
                System.out.println("⤷ Atividade marcada como 'Não Concluída'.");
                System.out.println();

            }

            try {

                Thread.sleep(2000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        }

    }

    // Método que exclue uma atividade de acordo o id de atividade fornecido pelo
    // usuário
    public static void suprimirAtividade(ArrayList<String> tarefas, ArrayList<StringBuilder> estadoTarefas) {

        if (tarefas.isEmpty() == true) {

            System.out.println("⤷ Não existem atividades registradas no momento.");

            try {

                Thread.sleep(2000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        } else {

            System.out.println("Selecione a atividade que deseja excluir:");
            System.out.println();

            elencarAtividades(tarefas, estadoTarefas);

            int suprimir = sc.nextInt();
            System.out.println("﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌");

            tarefas.remove((suprimir - 1));

            System.out.println("⤷ Atividade excluída.");

            try {

                Thread.sleep(3000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        }

    }

    // Método que finaliza a execução do programa
    public static boolean encerrarSessao() {

        char encerrar = 0;

        do {

            System.out.println("Tem certeza de que deseja encerrar a sessão? S/N");
            System.out.println();

            encerrar = sc.next().charAt(0);
            System.out.println("﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌");

            encerrar = Character.toUpperCase(encerrar);

            if (encerrar == 'S') {

                return true;

            } else if (encerrar == 'N') {

                return false;

            } else {

                System.out.println("Por favor, digite apenas 's' (sim) ou 'n' (não)");
                System.out.println();

                try {

                    Thread.sleep(2000);

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                }

            }

        } while (encerrar != 'S' && encerrar != 'N');

        return false;

    }

    /*
     * Em alguns métodos são adicionados Sleep Threads (dentro de Try Catches para o
     * tratamento de exceções) para dinamizar a visualização do êxito da realização
     * das operações requisitadas; Os tempos variam de acordo com a importância da
     * saída e quantidade de itens, esses valores podem ser alterados futuramente.
     */
}