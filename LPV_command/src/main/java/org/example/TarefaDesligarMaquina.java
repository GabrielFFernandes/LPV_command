package org.example;

public class TarefaDesligarMaquina implements Tarefa {
    private MaquinaTextil maquina;

    public TarefaDesligarMaquina(MaquinaTextil maquina) {
        this.maquina = maquina;
    }

    @Override
    public void executar() {
        this.maquina.desligar();
    }

    @Override
    public void cancelar() {
        this.maquina.ligar();
    }
}