/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.aplicativo.model;
import java.time.LocalDateTime;

public class Tarefa {
    private Long id;
    private String titulo;
    private String descricao;
    private LocalDateTime datahora;
    private boolean completa;
    
    
      //Construtor com parametro
    public Tarefa(String titulo, String descricao) {
       this.titulo = titulo;
       this.descricao = descricao;
       this.datahora = LocalDateTime.now();
       this.completa = false;
    }

    public Tarefa(Long p_id,String p_titulo, String p_descricao, boolean p_completa){
        this.id = p_id; 
        this.titulo = p_titulo;
        this.descricao = p_descricao;
        this.datahora = LocalDateTime.now();
        this.completa = false;
    }

    public Long getId(){
        return id;
    }
    
    public void setId(Long id){
        this.id = id;
    }
 
    public void printarTarefa(){
        System.out.println("Nome da tarefa:" + this.titulo + "|| Descricao:" + this.descricao + "|| Esta completa?:"+ this.completa );
    }
    
    public String getTitulo(){
        return titulo;
    }
  
    public void setNome(String titulo){
        this.titulo = titulo;
    }
  
    public String getDescricao(){
        return descricao;
    }
  
    public void setDescricao(String descricao){
        this.descricao = descricao;
    }

    public LocalDateTime getDataHora(){
        return datahora;
    }

    public void setDataHora(LocalDateTime datahora){
        this.datahora = datahora;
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


    
  
