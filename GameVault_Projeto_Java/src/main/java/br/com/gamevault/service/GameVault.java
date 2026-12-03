package br.com.gamevault.service;
import br.com.gamevault.dao.GameVaultDAO;import br.com.gamevault.model.*;import java.util.*;
public class GameVault {
 private String nome;private final GameVaultDAO dao;
 public GameVault(String nome,GameVaultDAO dao){this.nome=nome;this.dao=dao;}
 public String getNome(){return nome;}
 public void adicionarJogo(ItemJogo j)throws Exception{dao.cadastrarJogo(j);}
 public List<ItemJogo> listarJogos()throws Exception{return dao.listarJogos();}
 public List<ItemJogo> listarDisponiveis()throws Exception{return dao.listarDisponiveis();}
 public List<ItemJogo> buscarPorTitulo(String titulo)throws Exception{return dao.buscarPorTitulo(titulo);}
 public boolean possuiJogoDisponivel(String titulo)throws Exception{return buscarPorTitulo(titulo).stream().anyMatch(ItemJogo::isDisponivel);}
 public void emprestarJogo(long idJogo,Usuario u)throws Exception{dao.emprestar(idJogo,u.getId());}
 public void devolverJogo(long idJogo)throws Exception{dao.devolver(idJogo);}
 public List<ItemJogo> listarEmprestadosPara(Usuario u)throws Exception{return dao.listarEmprestadosPara(u);}
 public void devolverTodosDoUsuario(Usuario u)throws Exception{dao.devolverTodos(u.getId());}
 public void emprestarVarios(List<Long> ids,Usuario u)throws Exception{for(long id:ids)dao.emprestar(id,u.getId());}
 public int calcularPrazoMedioEmprestimo()throws Exception{return dao.calcularPrazoMedioEmprestimo();}
 public int calcularPrazoMedioPorTipo(String tipo)throws Exception{return dao.calcularPrazoMedioPorTipo(tipo);}
 public int contarPorTipo(String tipo)throws Exception{return dao.contarPorTipo(tipo);}
 public int contarPorPlataforma(String plataforma)throws Exception{return dao.contarPorPlataforma(plataforma);}
}