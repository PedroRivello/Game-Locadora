package br.com.gamevault.dao;
import br.com.gamevault.model.*;import java.sql.*;import java.util.*;
public class GameVaultDAO {
 private long acervoId() throws SQLException{
  try(Connection c=Conexao.abrir();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT id FROM gamevault ORDER BY id LIMIT 1")){
   if(!r.next())throw new SQLException("Nenhum acervo cadastrado.");return r.getLong(1);
  }
 }
 public Usuario cadastrarUsuario(String nome)throws SQLException{
  try(Connection c=Conexao.abrir();PreparedStatement p=c.prepareStatement("INSERT INTO usuario(nome) VALUES(?)",Statement.RETURN_GENERATED_KEYS)){
   p.setString(1,nome);p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){r.next();return new Usuario(r.getLong(1),nome);}
  }
 }
 public List<Usuario> listarUsuarios()throws SQLException{
  List<Usuario> l=new ArrayList<>();try(Connection c=Conexao.abrir();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM usuario ORDER BY nome")){
   while(r.next())l.add(new Usuario(r.getLong("id"),r.getString("nome")));
  }return l;
 }
 public Usuario buscarUsuario(long id)throws SQLException{
  try(Connection c=Conexao.abrir();PreparedStatement p=c.prepareStatement("SELECT * FROM usuario WHERE id=?")){
   p.setLong(1,id);try(ResultSet r=p.executeQuery()){return r.next()?new Usuario(r.getLong("id"),r.getString("nome")):null;}
  }
 }
 public void cadastrarJogo(ItemJogo j)throws SQLException{
  String sql="INSERT INTO item_jogo(gamevault_id,tipo,titulo,genero,ano_lancamento,plataforma,estado_conservacao,tamanho_gb) VALUES(?,?,?,?,?,?,?,?)";
  try(Connection c=Conexao.abrir();PreparedStatement p=c.prepareStatement(sql)){
   p.setLong(1,acervoId());p.setString(2,j.getTipo());p.setString(3,j.getTitulo());p.setString(4,j.getGenero());p.setInt(5,j.getAnoLancamento());p.setString(6,j.getPlataforma());
   if(j instanceof JogoFisico f){p.setString(7,f.getEstadoConservacao());p.setNull(8,Types.DECIMAL);}
   else {p.setNull(7,Types.VARCHAR);p.setDouble(8,((JogoDigital)j).getTamanhoGB());}p.executeUpdate();
  }
 }
 private List<ItemJogo> consultar(String where,Object value)throws SQLException{
  List<ItemJogo> l=new ArrayList<>();String sql="SELECT i.*,u.id uid,u.nome unome FROM item_jogo i LEFT JOIN usuario u ON u.id=i.usuario_id WHERE "+where+" ORDER BY i.titulo";
  try(Connection c=Conexao.abrir();PreparedStatement p=c.prepareStatement(sql)){
   if(value instanceof String)p.setString(1,(String)value);if(value instanceof Long)p.setLong(1,(Long)value);
   try(ResultSet r=p.executeQuery()){while(r.next()){
    Usuario u=r.getObject("uid")==null?null:new Usuario(r.getLong("uid"),r.getString("unome"));
    ItemJogo j="FISICO".equals(r.getString("tipo"))?
     new JogoFisico(r.getLong("id"),r.getString("titulo"),r.getString("genero"),r.getInt("ano_lancamento"),r.getString("plataforma"),r.getString("estado_conservacao"),u):
     new JogoDigital(r.getLong("id"),r.getString("titulo"),r.getString("genero"),r.getInt("ano_lancamento"),r.getString("plataforma"),r.getDouble("tamanho_gb"),u);
    l.add(j);
   }}
  }return l;
 }
 public List<ItemJogo> listarJogos()throws SQLException{return consultar("1=1",null);}
 public List<ItemJogo> listarDisponiveis()throws SQLException{return consultar("i.usuario_id IS NULL",null);}
 public List<ItemJogo> buscarPorTitulo(String t)throws SQLException{return consultar("LOWER(i.titulo) LIKE LOWER(?)","%"+t+"%");}
 public List<ItemJogo> listarEmprestadosPara(Usuario u)throws SQLException{return consultar("i.usuario_id=?",u.getId());}
 public void emprestar(long jogoId,long usuarioId)throws SQLException{
  try(Connection c=Conexao.abrir();PreparedStatement p=c.prepareStatement("UPDATE item_jogo SET usuario_id=? WHERE id=? AND usuario_id IS NULL")){
   p.setLong(1,usuarioId);p.setLong(2,jogoId);if(p.executeUpdate()==0)throw new SQLException("Jogo não encontrado ou já emprestado.");
  }
 }
 public void devolver(long jogoId)throws SQLException{
  try(Connection c=Conexao.abrir();PreparedStatement p=c.prepareStatement("UPDATE item_jogo SET usuario_id=NULL WHERE id=? AND usuario_id IS NOT NULL")){
   p.setLong(1,jogoId);if(p.executeUpdate()==0)throw new SQLException("Empréstimo não encontrado.");
  }
 }
 public void devolverTodos(long usuarioId)throws SQLException{
  try(Connection c=Conexao.abrir();PreparedStatement p=c.prepareStatement("UPDATE item_jogo SET usuario_id=NULL WHERE usuario_id=?")){p.setLong(1,usuarioId);p.executeUpdate();}
 }
 public int calcularPrazoMedioEmprestimo()throws SQLException{return calcularPrazoMedio(null);}
 public int calcularPrazoMedioPorTipo(String tipo)throws SQLException{return calcularPrazoMedio(tipo);}
 private int calcularPrazoMedio(String tipo)throws SQLException{
  String sql="SELECT tipo,COUNT(*) qtd FROM item_jogo"+(tipo==null?"":" WHERE tipo=?")+" GROUP BY tipo";
  int soma=0,total=0;
  try(Connection c=Conexao.abrir();PreparedStatement p=c.prepareStatement(sql)){
   if(tipo!=null)p.setString(1,tipo);
   try(ResultSet r=p.executeQuery()){while(r.next()){
    int prazo="FISICO".equals(r.getString("tipo"))?7:3;
    soma+=prazo*r.getInt("qtd");total+=r.getInt("qtd");
   }}
  }
  return total==0?0:Math.round((float)soma/total);
 }

 public int contarPorTipo(String tipo)throws SQLException{
  try(Connection c=Conexao.abrir();PreparedStatement p=c.prepareStatement("SELECT COUNT(*) FROM item_jogo WHERE tipo=?")){
   p.setString(1,tipo);try(ResultSet r=p.executeQuery()){r.next();return r.getInt(1);}
  }
 }
 public int contarPorPlataforma(String plataforma)throws SQLException{
  try(Connection c=Conexao.abrir();PreparedStatement p=c.prepareStatement("SELECT COUNT(*) FROM item_jogo WHERE LOWER(plataforma)=LOWER(?)")){
   p.setString(1,plataforma);try(ResultSet r=p.executeQuery()){r.next();return r.getInt(1);}
  }
 }
}