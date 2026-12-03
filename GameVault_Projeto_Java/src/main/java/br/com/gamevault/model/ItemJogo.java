package br.com.gamevault.model;
public abstract class ItemJogo {
 private Long id; private String titulo,genero,plataforma; private int anoLancamento; private Usuario emprestadoPara;
 protected ItemJogo(Long id,String titulo,String genero,int ano,String plataforma,Usuario usuario){
  this.id=id;this.titulo=titulo;this.genero=genero;this.anoLancamento=ano;this.plataforma=plataforma;this.emprestadoPara=usuario;
 }
 protected ItemJogo(String titulo,String genero,int ano,String plataforma){this(null,titulo,genero,ano,plataforma,null);}
 public Long getId(){return id;} public String getTitulo(){return titulo;} public String getGenero(){return genero;}
 public int getAnoLancamento(){return anoLancamento;} public String getPlataforma(){return plataforma;}
 public Usuario getEmprestadoPara(){return emprestadoPara;} public boolean isDisponivel(){return emprestadoPara==null;}
 public void emprestar(Usuario u){if(u==null)throw new IllegalArgumentException("Usuário inválido.");if(!isDisponivel())throw new IllegalStateException("Jogo já emprestado.");emprestadoPara=u;}
 public void devolver(){if(isDisponivel())throw new IllegalStateException("Jogo já está disponível.");emprestadoPara=null;}
 public abstract int getPrazoEmprestimoDias(); public abstract String getTipo();
 public abstract String getDetalhe();
 public String toString(){return "["+id+"] "+titulo+" | "+getTipo()+" | "+genero+" | "+anoLancamento+" | "+plataforma+" | "+(isDisponivel()?"Disponível":"Com "+emprestadoPara.getNome())+" | "+getDetalhe();}
}