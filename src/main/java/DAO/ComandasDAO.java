package DAO;
import Model.Comandas;
import Conexao.Conexao;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class ComandasDAO{
    public void incluir(Comandas comanda){

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("INSERT INTO COMANDAS (nome) VALUES (?)");
            stmt.setString(1, comanda.getNome());
            stmt.executeUpdate();
            System.out.println("Comanda " + comanda.getNome() + " inserida com sucesso");
        } catch (SQLException ex) {
            ex.printStackTrace();
            throw new RuntimeException("Erro ao inserir informação no banco de dados");
        } finally {
            Conexao.fecharConexao(con, stmt);
        }

    }


    public void alterar(Comandas comanda) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("UPDATE COMANDAS SET nome = ? where id = ? ");

            stmt.setString(1, comanda.getNome());

            stmt.setInt(2, comanda.getId());


            stmt.executeUpdate();

            System.out.println("Comanda " + comanda.getNome() + " alterado com sucesso");


        } catch (SQLException ex) {
            ex.printStackTrace();

            throw new RuntimeException("Erro ao inserir informação no banco de dados");
        } finally {
            Conexao.fecharConexao(con, stmt);

        }

    }




    public void excluir(Comandas comanda) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement("DELETE from CURSO WHERE id = ?");

            stmt.setInt(1, comanda.getId());


            stmt.executeUpdate();

            System.out.println("Comanda " + comanda.getNome() + " excluída com sucesso");


        } catch (SQLException ex) {
            ex.printStackTrace();

            throw new RuntimeException("Erro ao inserir informação no banco de dados");
        } finally {
            Conexao.fecharConexao(con, stmt);

        }

    }



    public List<Comandas> consulta(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        ResultSet rs = null;


        List<Comandas> comanda = new ArrayList<Comandas>();


        try{

            stmt = con.prepareStatement("select id, nome from COMANDAS");
            rs = stmt.executeQuery();

            while (rs.next()){
                Comandas comanda =  new Comandas();

                comanda.setId(rs.getInt("id"));
                comanda.setNome(rs.getString("nome"));


                comanda.add(comanda);

            }


        }catch (SQLException s){
            s.printStackTrace();

        }

        finally {
            Conexao.fecharConexao(con, stmt);

        }

        return comanda;


    }


}