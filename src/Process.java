class Process {
    String id;
    int tempoExecucao;

    public Process(String id, int tempoExecucao) {
        this.id = id;
        this.tempoExecucao = tempoExecucao;
    }

    @Override
    public String toString() {
        return "Processo: " + id + " - Tempo de Execucao: " + tempoExecucao;
    }
}