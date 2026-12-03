package br.com.gamevault.dao;
import java.sql.*;import java.util.*;import java.io.*;
public class Conexao {
 private static final Properties P=new Properties();
 static {try(InputStream in=Conexao.class.getClassLoader().getResourceAsStream("db.properties")){if(in==null)throw new RuntimeException("db.properties não encontrado");P.load(in);}catch(Exception e){throw new ExceptionInInitializerError(e);}}
 public static Connection abrir() throws SQLException{return DriverManager.getConnection(P.getProperty("db.url"),P.getProperty("db.user"),P.getProperty("db.password"));}
}