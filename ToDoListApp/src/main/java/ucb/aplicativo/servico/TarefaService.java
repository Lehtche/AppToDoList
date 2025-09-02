package ucb.aplicativo.servico;

import java.util.ArrayList;
import java.util.List;

import ucb.aplicativo.model.Tarefa;

public class TarefaService {
    
    private List<Tarefa> tarefas = new ArrayList<>();
    private long  proximoId = 1L;

    public void criar(String titulo, String descricao) {
        Tarefa novaTarefa = new Tarefa(proximoId++,titulo, descricao, false); 
        novaTarefa.setId (proximoId); 
        tarefas.add(novaTarefa);

    }
}
