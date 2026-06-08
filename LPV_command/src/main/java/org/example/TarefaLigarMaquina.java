package org.example;

public class TarefaLigarMaquina implements Tarefa {
    private MaquinaTextil maquina;

    public TarefaLigarMaquina(MaquinaTextil maquina) {
        this.maquina = maquina;
    }

    @Override
    public void executar() {
        this.maquina.ligar();
    }

    @Override
    public void cancelar() {
        this.maquina.desligar();
    }
}