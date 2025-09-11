package com.mycompany.apptodolist;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

import ucb.aplicativo.model.Tarefa;
import ucb.aplicativo.servico.TarefaService;

public class AppToDoList {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        Scanner entrada = new Scanner(System.in);
        TarefaService servico = new TarefaService();

        while (true) {
            System.out.println("\n======= GERENCIADOR DE TAREFAS =======");
            System.out.println("1. Criar Tarefa");
            System.out.println("2. Listar Tarefas");
            System.out.println("3. Atualizar Tarefa");
            System.out.println("4. Concluir Tarefa");
            System.out.println("5. Remover Tarefa");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = entrada.nextInt();
            entrada.nextLine(); // Limpa o buffer do scanner

            switch (opcao) {
                case 1 -> {
                    System.out.print("Titulo: ");
                    String titulo = entrada.nextLine();
                    System.out.print("Descrição: ");
                    String descricao = entrada.nextLine();
                    Tarefa nova = servico.criar(titulo, descricao);
                    System.out.println("Tarefa criada com sucesso!");
                }
                case 2 -> {
                    List<Tarefa> tarefas = servico.listarTarefas();
                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada.");
                    } else {
                        System.out.println("Lista de Tarefas:");
                        for (Tarefa t : tarefas) {
                            System.out.println("ID: " + t.getId());
                            System.out.println("Titulo: " + t.getTitulo());
                            System.out.println("Descrição: " + t.getDescricao());
                            System.out.println("Data de criação: " + t.getDataHora());
                            System.out.println("Status: " + (t.isCompleta() ? "Completa" : "Pendente"));
                            System.out.println(">>>>>>> \n");
                        }
                    }
                }
                case 3 -> {
                    System.out.print("Digite o ID da tarefa que deseja atualizar: ");
                    Long id = entrada.nextLong();
                    entrada.nextLine(); 
                    
                    System.out.print("Novo titulo: ");
                    String novoTitulo = entrada.nextLine();
                    System.out.print("Nova Descrição: ");
                    String novaDescricao = entrada.nextLine();
                    
                    Tarefa tarefaAtualizada = servico.atualizarTarefa(id, novoTitulo, novaDescricao);
                    
                    if (tarefaAtualizada != null) {
                        System.out.println("Tarefa atualizada com sucesso!");
                    } else {
                        System.out.println("Tarefa com o ID " + id + " não encontrada.");
                    }
                }
                case 4 -> {
                    System.out.print("Digite o ID da tarefa que deseja marcar como concluída: ");
                    Long id = entrada.nextLong();
                    entrada.nextLine();

                    Tarefa tarefaConcluida = servico.marcarComoConcluida(id);

                    if (tarefaConcluida != null) {
                        System.out.println("Tarefa marcada como concluída com sucesso!");
                    } else {
                        System.out.println("Tarefa com o ID " + id + " não encontrada.");
                    }
                }
                case 5 -> {
                    System.out.print("Digite o ID da tarefa que deseja remover: ");
                    Long id = entrada.nextLong();
                    entrada.nextLine();

                    boolean removida = servico.removerTarefa(id);

                    if (removida) {
                        System.out.println("Tarefa removida com sucesso!");
                    } else {
                        System.out.println("Tarefa com o ID " + id + " não encontrada.");
                    }
                }
                case 6 -> {
                    System.out.println("Saindo do programa. Até mais!");
                    entrada.close();
                    return;
                }
                default -> {
                    System.out.println("Opção inválida! Por favor, tente novamente.");
                }
            }
        }
    }
}