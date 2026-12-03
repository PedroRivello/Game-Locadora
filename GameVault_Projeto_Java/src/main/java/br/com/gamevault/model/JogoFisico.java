package br.com.gamevault.model;
public class JogoFisico extends ItemJogo {
 private String estadoConservacao;
 public JogoFisico(Long id,String t,String g,int a,String p,String estado,Usuario u){super(id,t,g,a,p,u);estadoConservacao=estado;}
 public JogoFisico(String t,String g,int a,String p,String estado){this(null,t,g,a,p,estado,null);}
 public String getEstadoConservacao(){return estadoConservacao;}
 public int getPrazoEmprestimoDias(){return 7;} public String getTipo(){return "FISICO";}
 public String getDetalhe(){return "Conservação: "+estadoConservacao;}
}