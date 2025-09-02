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
    private boolean completa;
    
    
      //Construtor com parametro
 public Tarefas(String t_nome, String t_descricao){ 
     this.nome = t_nome;
     this.descricao = t_descricao;
     this.completa = false;
    }
 
  public void printarTarefa(){
        System.out.println("Nome da tarefa:" + this.nome + "|| Descricao:" + this.descricao + "|| Esta completa?:"+ this.completa );
    }
    
  public String getNome(){
      return nome;
  }
  
  public void setNome(String nome){
      this.nome = nome;
  }
  
  public String getDescricao(){
      return descricao;
  }
  
  public void setDescricao(String descricao){
      this.descricao = descricao;
  }
  
   // Getter para a variável booleana
    public boolean isCompleta() {
        return completa;
    }

    // Setter para a variável booleana
    public void setCompleta(boolean completa) {
        this.completa = completa;
    }

  
    
}// end class Tarefas


    
  
