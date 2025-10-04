package exerciciodao.DAO;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
import exerciciodao.classes.carro;
import exerciciodao.util.conexaoAulaDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class carroDAO {

    private Connection conn;

    public carroDAO() {
        try {
            this.conn = conexaoAulaDAO.getConnection();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro de conexão: " + ":\n" + e.getMessage());
        }
    }

    public ArrayList listar() {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;
        ArrayList Agenda = new ArrayList();

        try {
            String SQL = "SELECT * FROM carros";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            rs = ps.executeQuery();

            while (rs.next()) {
                int ID = rs.getInt("id");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                String cor = rs.getString("cor");
                char tipo;
                if (rs.getString("tipo") == null) {
                    tipo = ' ';
                } else {
                    tipo = (rs.getString("tipo")).charAt(0);
                }
                float preco = rs.getFloat("preco");
                int ano = rs.getInt("ano");
                int quilometragem = rs.getInt("quilometragem");
                String placa = rs.getString("placa");

                Agenda.add(new carro(ID, marca, modelo, cor, tipo, placa, ano, preco, quilometragem));

            }

        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao listar  " + sqle);
        } finally {
            conexaoAulaDAO.close(connL, ps);
        }

        return Agenda;
    }

    public void inserir(carro pessoa) {

        PreparedStatement ps = null;
        Connection connL = null;

        if (pessoa == null) {
            JOptionPane.showMessageDialog(null, "O objeto carro não pode ser nulo.");
        }
        try {
            String SQL = "INSERT INTO carros (marca,  modelo,  cor, tipo, placa,  ano, preco,quilometragem) "
                    + "values (?,?,?,?,?,?,?,?)";

            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setString(1, pessoa.getMarca());
            ps.setString(2, pessoa.getModelo());
            ps.setString(3, pessoa.getCor());
            ps.setString(4, Character.toString(pessoa.getTipo()));
            ps.setString(5, pessoa.getPlaca());
            ps.setInt(6, pessoa.getAno());
            ps.setFloat(7, pessoa.getPreco());
            ps.setInt(8, pessoa.getQuilometragem());

            ps.executeUpdate();

        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir um novo carro " + sqle);
        } finally {
            conexaoAulaDAO.close(connL, ps);
        }
    }

    public carro procurar(int ID) {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;
        carro pessoa = new carro();
        pessoa = null;

        try {
            String SQL = "SELECT * FROM carros WHERE id = ?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1, ID);
            rs = ps.executeQuery();
            while (rs.next()) {
                ID = rs.getInt("id");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                String cor = rs.getString("cor");
                char tipo;
                if (rs.getString("tipo") == null) {
                    tipo = ' ';
                } else {
                    tipo = (rs.getString("tipo")).charAt(0);
                }
                float preco = rs.getFloat("preco");
                int ano = rs.getInt("ano");
                int quilometragem = rs.getInt("quilometragem");
                String placa = rs.getString("placa");
                pessoa = new carro(ID, marca, modelo, cor, tipo, placa, ano, preco, quilometragem);
            }

        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao listar  " + sqle);
        } finally {

            // conexaoAulaDAO.close(connL, ps);
        }

        return pessoa;
    }

public void atualizar(carro pessoa) {
    if (pessoa == null) {
        JOptionPane.showMessageDialog(null, "O objeto carro não pode ser nulo.");
        return;
    }

    String SQL = "UPDATE carros SET marca=?, modelo=?, cor=?, tipo=?, placa=?, ano=?, preco=?, quilometragem=? WHERE id=?";
    
    // Uso de try-with-resources para garantir que os recursos sejam fechados automaticamente
    try (Connection connL = this.conn;
         PreparedStatement ps = connL.prepareStatement(SQL)) {
         
        ps.setString(1, pessoa.getMarca());
        ps.setString(2, pessoa.getModelo());
        ps.setString(3, pessoa.getCor());
        ps.setString(4, Character.toString(pessoa.getTipo()));
        ps.setString(5, pessoa.getPlaca());
        ps.setInt(6, pessoa.getAno());
        ps.setFloat(7, pessoa.getPreco());
        ps.setInt(8, pessoa.getQuilometragem());
        ps.setInt(9, pessoa.getId());

        int rowsUpdated = ps.executeUpdate();
        if (rowsUpdated > 0) {
            JOptionPane.showMessageDialog(null, "Carro atualizado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Nenhum carro foi atualizado.");
        }

    } catch (SQLException sqle) {
        JOptionPane.showMessageDialog(null, "Erro ao editar carro: " + sqle.getMessage());
    }
}


    public void excluir(carro pessoa) {
        PreparedStatement ps = null;
        Connection connL = null;
        if (pessoa == null) {
            JOptionPane.showMessageDialog(null, "O objeto carro não pode ser nulo.");
        }

        try {
            String SQL = "DELETE FROM carros WHERE id=?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1, pessoa.getId());
            ps.executeUpdate();
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir carro " + sqle);
        } finally {
            conexaoAulaDAO.close(connL, ps);
        }
    }

}
