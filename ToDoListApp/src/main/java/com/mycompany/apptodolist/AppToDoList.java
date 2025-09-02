/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.apptodolist;
import ucb.aplicativo.model.Tarefa;
/**
 *
 * @author leticia.delmilio
 */
public class AppToDoList {

    public static void main(String[] args) {
        Tarefa minhaTarefa = new Tarefa("Fazer a atividade","Criar um código");
        
        minhaTarefa.printarTarefa();
        
        minhaTarefa.setCompleta(true);
        System.out.println("A tarefa está completa? " + minhaTarefa.isCompleta());
    }
}
