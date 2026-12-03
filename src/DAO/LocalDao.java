package DAO;

import entidades.Local;
import interfaces.ICRUDlocal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

public class LocalDao implements ICRUDlocal {

    @Override
    public Local inserir(Local lc) {
        try {
            String sql = "insert into tb_locais(nome, endereco, nome_responsavel, celular_responsavel, email_responsavel) values(?,?,?,?,?)";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setString(1, lc.getNome());
            stm.setString(2, lc.getEndereco());
            stm.setString(3, lc.getNomeResponsavel());
            stm.setString(4, lc.getCelularResponsavel());
            stm.setString(5, lc.getEmailResponsavel());
            stm.execute();
            return lc;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }

    @Override
    public Local alterar(Local lc) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void deletar(int id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Local consultar(int id) {
        Local lc = new Local();
        try {
            String sql = "select * from tb_locais where id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                preencher(lc, rs);
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return lc;
    }

    @Override
    public List<Local> consultar() {
        List<Local> locais = new ArrayList<>();
        try {
            String sql = "select * from tb_locais order by nome";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Local lc = new Local();
                preencher(lc, rs);
                locais.add(lc);
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return locais;
    }

    private void preencher(Local lc, ResultSet rs) throws SQLException {
        lc.setId(rs.getInt("id"));
        lc.setNome(rs.getString("nome"));
        lc.setEndereco(rs.getString("endereco"));
        lc.setNomeResponsavel(rs.getString("nome_responsavel"));
        lc.setCelularResponsavel(rs.getString("celular_responsavel"));
        lc.setEmailResponsavel(rs.getString("email_responsavel"));
    }
}
