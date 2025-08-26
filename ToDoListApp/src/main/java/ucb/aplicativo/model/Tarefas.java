/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.aplicativo.model;

/**
 *
 * @author leticia.delmilio
 */
public class Tarefas {
    private String nome;
    private String descricao;
    
    
      //Construtor com parametro
 public Tarefas(String t_nome, String t_descricao){ 
     this.nome = t_nome;
     this.descricao = t_descricao;
    }
 
  public void printarTarefa(){
        System.out.println("Nome da tarefa:" + this.nome + "Descricao:" + this.descricao);
    }
    
    
}// end class Tarefas


    
  
