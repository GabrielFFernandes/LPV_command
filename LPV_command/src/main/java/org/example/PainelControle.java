package org.example;

import java.util.ArrayList;
import java.util.List;

public class PainelControle {
    private List<Tarefa> historicoTarefas = new ArrayList<>();

    public void executarTarefa(Tarefa tarefa) {
        this.historicoTarefas.add(tarefa);
        tarefa.executar();
    }

    public void cancelarUltimaTarefa() {
        if (!historicoTarefas.isEmpty()) {
            int indiceUltimaTarefa = historicoTarefas.size() - 1;
            Tarefa tarefa = historicoTarefas.get(indiceUltimaTarefa);

            tarefa.cancelar();
            historicoTarefas.remove(indiceUltimaTarefa);
        }
    }
}