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

    public Tarefa buscarPorid(Long id) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId().equals(id)) {
                return tarefa;
            }
        }
        return null;
    }
}
