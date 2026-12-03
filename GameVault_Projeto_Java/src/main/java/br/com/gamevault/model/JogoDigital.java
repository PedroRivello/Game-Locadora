package br.com.gamevault.model;
public class JogoDigital extends ItemJogo {
 private double tamanhoGB;
 public JogoDigital(Long id,String t,String g,int a,String p,double tamanho,Usuario u){super(id,t,g,a,p,u);tamanhoGB=tamanho;}
 public JogoDigital(String t,String g,int a,String p,double tamanho){this(null,t,g,a,p,tamanho,null);}
 public double getTamanhoGB(){return tamanhoGB;}
 public int getPrazoEmprestimoDias(){return 3;} public String getTipo(){return "DIGITAL";}
 public String getDetalhe(){return "Tamanho: "+tamanhoGB+" GB";}
}