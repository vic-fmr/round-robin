import java.util.LinkedList;
import java.util.Queue;

public class Main {

    public static void main(String[] args) {

        Queue<Process> filaDeProcessos = new LinkedList<>();


        filaDeProcessos.add(new Process("P1", 5));
        filaDeProcessos.add(new Process("P2", 7));
        filaDeProcessos.add(new Process("P3", 3));


        int quantum = 2;

        System.out.println("Iniciando simulacao Round Robin com quantum = " + quantum);
        System.out.println("----------------------------------------------");

        System.out.println("Processos");

        for(Process process : filaDeProcessos){
            System.out.println(process.toString());
        }

        System.out.println("------------------------");


        while (!filaDeProcessos.isEmpty()) {

            Process processoAtual = filaDeProcessos.poll();

            if (processoAtual.tempoExecucao > 0) {
                int tempoExecutadoNesteCiclo = Math.min(quantum, processoAtual.tempoExecucao);


                processoAtual.tempoExecucao -= tempoExecutadoNesteCiclo;


                System.out.println(
                        processoAtual.id + " executou " + tempoExecutadoNesteCiclo +
                                " unidades (restam " + processoAtual.tempoExecucao + ")"
                );


                if (processoAtual.tempoExecucao > 0) {
                    filaDeProcessos.add(processoAtual);
                } else {
                    System.out.println(">>> Processo " + processoAtual.id + " concluido! <<<");
                }
            }
        }

        System.out.println("\nTodos os processos foram concluidos!");
    }
}