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
            System.out.println("4. Remover Tarefa");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = entrada.nextInt();
            entrada.nextLine(); // Limpa o buffer do scanner

            switch (opcao) {
                case 1 ->{
                    System.out.print("Titulo: ");
                    String titulo = entrada.nextLine();
                    System.out.print("Descrição: ");
                    String descricao = entrada.nextLine();
                    Tarefa nova = servico.criarTarefa(titulo, descricao);
                }
                case 2->{
                    List<Tarefa> tarefa = servico.listarTarefas();
                    if (tarefa.isEmpty()){
                    System.out.println(" Nenhuma tafera cadastrada. ");
                    } else {
                        System.out.println("Lista de Tarefas:");
                        for (Tarefa t : tarefa){
                        System.out.println(" Titulo: " + t.getTitulo());
                        System.out.println(" Descrição: " + t.getDescricao());
                        System.out.println(" Data de criação: " + t.getDataHora());
                        System.out.println(" >>>>>>> \n");
                        }
                        }
                }
                case 3->{
                    System.out.print("Digite o ID da tarefa que deseja atualizar: ");
                    String id = entrada.nextLine();
                    entrada.nextLine();
                    
                    System.out.print("Novo titulo: ");
                    String novoTitulo = entrada.nextLine();
                    System.out.print("Nova Descrição: ");
                    String novaDescrcao = entrada.nextLine();
                    System.out.print("Está completo? (true/false): ");
                    boolean completa = entrada.nextBoolean();
                }
                case 4->{
                }
                case 5 ->{
                    System.out.println("Saindo do programa. Até mais!");
                    entrada.close();
                    return; // ou System.exit(0);
                }
                default->{
                    System.out.println("Opção inválida! Por favor, tente novamente.");
                }
            }
        }
    }
}
