package br.com.gamevault.model;
public class Usuario {
 private Long id; private String nome;
 public Usuario(Long id,String nome){this.id=id;this.nome=nome;}
 public Usuario(String nome){this(null,nome);}
 public Long getId(){return id;} public String getNome(){return nome;}
 public String toString(){return "ID: "+id+" | "+nome;}
}