package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PainelControleTest {

    private PainelControle painel;
    private MaquinaTextil maquinaTecelagem;

    @BeforeEach
    public void setUp() {
        painel = new PainelControle();
        maquinaTecelagem = new MaquinaTextil();
    }

    @Test
    public void deveLigarMaquina() {
        Tarefa ligar = new TarefaLigarMaquina(maquinaTecelagem);
        painel.executarTarefa(ligar);

        assertEquals("Ligada", maquinaTecelagem.getEstado());
    }

    @Test
    public void deveDesligarMaquina() {
        painel.executarTarefa(new TarefaLigarMaquina(maquinaTecelagem));

        Tarefa desligar = new TarefaDesligarMaquina(maquinaTecelagem);
        painel.executarTarefa(desligar);

        assertEquals("Desligada", maquinaTecelagem.getEstado());
    }

    @Test
    public void deveCancelarUltimaTarefaRetornandoMaquinaParaDesligada() {
        Tarefa ligar = new TarefaLigarMaquina(maquinaTecelagem);

        painel.executarTarefa(ligar);
        assertEquals("Ligada", maquinaTecelagem.getEstado());

        painel.cancelarUltimaTarefa();
        assertEquals("Desligada", maquinaTecelagem.getEstado());
    }

    @Test
    public void deveCancelarUltimaTarefaRetornandoMaquinaParaLigada() {
        painel.executarTarefa(new TarefaLigarMaquina(maquinaTecelagem));
        painel.executarTarefa(new TarefaDesligarMaquina(maquinaTecelagem));

        assertEquals("Desligada", maquinaTecelagem.getEstado());

        painel.cancelarUltimaTarefa();

        assertEquals("Ligada", maquinaTecelagem.getEstado());
    }
}