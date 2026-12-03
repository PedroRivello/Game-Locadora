package br.com.gamevault;
import br.com.gamevault.dao.*;import br.com.gamevault.model.*;import br.com.gamevault.service.GameVault;import java.util.*;
public class Main {
 private static final Scanner sc=new Scanner(System.in);private static final GameVaultDAO dao=new GameVaultDAO();private static final GameVault acervo=new GameVault("GameVault",dao);
 public static void main(String[]args){
  try(var c=Conexao.abrir()){System.out.println("Conectado ao MySQL — GameVault!");}catch(Exception e){System.out.println("Falha ao conectar: "+e.getMessage());return;}
  while(true){System.out.println("\n=== GAMEVAULT | ACERVO GAMER ===\n1 Cadastrar usuário\n2 Listar usuários\n3 Cadastrar jogo físico\n4 Cadastrar jogo digital\n5 Listar jogos\n6 Listar disponíveis\n7 Buscar por Titulo\n8 Emprestar jogo\n9 Devolver jogo\n10 Ver jogos emprestados por usuário\n11 Devolver todos de um usuário\n12 Relatórios\n0 Sair");
   int op=inteiro("Opcao: ");try{switch(op){
    case 1->System.out.println("Usuário cadastrado: "+dao.cadastrarUsuario(texto("Nome: ")));
    case 2->dao.listarUsuarios().forEach(System.out::println);
    case 3->{acervo.adicionarJogo(new JogoFisico(texto("Titulo: "),texto("Gênero: "),inteiro("Ano: "),texto("Plataforma (PS5, Xbox, Switch etc.): "),texto("Estado (Novo/Bom/Regular): ")));System.out.println("Jogo físico cadastrado!");}
    case 4->{acervo.adicionarJogo(new JogoDigital(texto("Titulo: "),texto("Gênero: "),inteiro("Ano: "),texto("Plataforma/loja (Steam, PSN, Xbox etc.): "),decimal("Tamanho em GB: ")));System.out.println("Jogo digital cadastrado!");}
    case 5->imprimir(acervo.listarJogos());case 6->imprimir(acervo.listarDisponiveis());
    case 7->imprimir(acervo.buscarPorTitulo(texto("Parte do Titulo: ")));
    case 8->{imprimir(acervo.listarDisponiveis());long id=inteiroLong("ID do jogo: ");Usuario u=selecionarUsuario();acervo.emprestarJogo(id,u);System.out.println("Empréstimo registrado.");}
    case 9->{imprimir(acervo.listarJogos());acervo.devolverJogo(inteiroLong("ID do jogo: "));System.out.println("Devolução registrada.");}
    case 10->{Usuario u=selecionarUsuario();imprimir(acervo.listarEmprestadosPara(u));}
    case 11->{Usuario u=selecionarUsuario();acervo.devolverTodosDoUsuario(u);System.out.println("Todos os jogos foram devolvidos.");}
    case 12->{System.out.println("Jogos físicos: "+acervo.contarPorTipo("FISICO"));System.out.println("Jogos digitais: "+acervo.contarPorTipo("DIGITAL"));System.out.println("Prazo médio geral: "+acervo.calcularPrazoMedioEmprestimo()+" dias");System.out.println("Prazo médio físico: "+acervo.calcularPrazoMedioPorTipo("FISICO")+" dias");System.out.println("Prazo médio digital: "+acervo.calcularPrazoMedioPorTipo("DIGITAL")+" dias");String p=texto("Plataforma para consultar (ou ENTER para pular): ");if(!p.isBlank())System.out.println("Na plataforma "+p+": "+acervo.contarPorPlataforma(p));}
    case 0->{System.out.println("Até a próxima!");return;}default->System.out.println("Opcao inválida.");
   }}catch(Exception e){System.out.println("Não foi possível concluir: "+e.getMessage());}
  }
 }
 private static Usuario selecionarUsuario()throws Exception{List<Usuario> us=dao.listarUsuarios();us.forEach(System.out::println);if(us.isEmpty())throw new Exception("Cadastre um usuário primeiro.");Usuario u=dao.buscarUsuario(inteiroLong("ID do usuário: "));if(u==null)throw new Exception("Usuário não encontrado.");return u;}
 private static void imprimir(List<ItemJogo> l){if(l.isEmpty())System.out.println("Nenhum jogo encontrado.");else l.forEach(System.out::println);}
 private static String texto(String m){System.out.print(m);return sc.nextLine().trim();}
 private static int inteiro(String m){while(true)try{return Integer.parseInt(texto(m));}catch(Exception e){System.out.println("Digite um número válido.");}}
 private static long inteiroLong(String m){while(true)try{return Long.parseLong(texto(m));}catch(Exception e){System.out.println("ID inválido.");}}
 private static double decimal(String m){while(true)try{return Double.parseDouble(texto(m).replace(',','.'));}catch(Exception e){System.out.println("Valor inválido.");}}
}