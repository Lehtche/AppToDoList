package ucb.aplicativo.servico;

import java.util.ArrayList;
import java.util.List;

import ucb.aplicativo.model.Tarefa;

public class TarefaService {
    
    private List<Tarefa> tarefas = new ArrayList<>();
    private long proximoId = 1L;

    public Tarefa criar(String titulo, String descricao) {
        Tarefa novaTarefa = new Tarefa(proximoId++, titulo, descricao, false); 
        tarefas.add(novaTarefa);
        return novaTarefa;
    }

    public List<Tarefa> listarTarefas() {
        return tarefas;
    }

    public Tarefa buscarPorId(Long id) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId().equals(id)) {
                return tarefa;
            }
        }
        return null;
    }

    public Tarefa atualizarTarefa(Long id, String novoTitulo, String novaDescricao) {
        Tarefa tarefa = buscarPorId(id);

        if (tarefa != null) {
            tarefa.setTitulo(novoTitulo);
            tarefa.setDescricao(novaDescricao);
            return tarefa;
        }
        return null;
    }

    public boolean removerTarefa(Long id) {
        Tarefa tarefaParaRemover = buscarPorId(id);

        if (tarefaParaRemover != null) {
            tarefas.remove(tarefaParaRemover);
            return true;
        }
        return false;
    }

    public Tarefa marcarComoConcluida(Long id) {
        Tarefa tarefa = buscarPorId(id);

        if (tarefa != null) {
            tarefa.setCompleta(true);
            return tarefa;
        }
        return null;
    }
}