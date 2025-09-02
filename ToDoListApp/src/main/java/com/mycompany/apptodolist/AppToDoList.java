/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.apptodolist;
import ucb.aplicativo.model.Tarefas;
/**
 *
 * @author leticia.delmilio
 */
public class AppToDoList {

    public static void main(String[] args) {
        Tarefas minhaTarefa = new Tarefas("Fazer a atividade","Criar um código");
        
        minhaTarefa.printarTarefa();
        
        minhaTarefa.setCompleta(true);
        System.out.println("A tarefa está completa? " + minhaTarefa.isCompleta());
    }
}
