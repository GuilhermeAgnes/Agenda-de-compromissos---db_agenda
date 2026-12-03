package DAO;

import entidades.Compromisso;
import entidades.Contato;
import entidades.Local;
import interfaces.ICRUDcompromisso;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

public class CompromissoDao implements ICRUDcompromisso {

    @Override
    public Compromisso inserir(Compromisso cp) {
        try {
            String sql = "insert into tb_compromissos(id_contato, id_local, data, hora, observacao) values(?,?,?,?,?)";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, cp.getContato().getId());
            stm.setInt(2, cp.getLocal().getId());
            stm.setDate(3, Date.valueOf(cp.getData()));
            stm.setTime(4, Time.valueOf(cp.getHora()));
            stm.setString(5, cp.getObservacao());
            stm.execute();
            return cp;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }

    @Override
    public Compromisso alterar(Compromisso cp) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void deletar(int id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Compromisso consultar(int id) {
        Compromisso cp = new Compromisso();
        try {
            String sql = SELECT_BASE + " where cp.id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                cp = montar(rs);
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return cp;
    }

    @Override
    public List<Compromisso> consultar() {
        List<Compromisso> compromissos = new ArrayList<>();
        try {
            String sql = SELECT_BASE + " order by cp.data, cp.hora";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                compromissos.add(montar(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return compromissos;
    }

    // Junta compromisso + contato + local numa só consulta
    private static final String SELECT_BASE
            = "select cp.id, cp.data, cp.hora, cp.observacao, "
            + "ct.id as ct_id, ct.nome as ct_nome, ct.email as ct_email, ct.celular as ct_celular, "
            + "lc.id as lc_id, lc.nome as lc_nome, lc.endereco as lc_endereco "
            + "from tb_compromissos cp "
            + "join tb_contatos ct on ct.id = cp.id_contato "
            + "join tb_locais lc on lc.id = cp.id_local";

    private Compromisso montar(ResultSet rs) throws SQLException {
        Contato ct = new Contato();
        ct.setId(rs.getInt("ct_id"));
        ct.setNome(rs.getString("ct_nome"));
        ct.setEmail(rs.getString("ct_email"));
        ct.setCelular(rs.getString("ct_celular"));

        Local lc = new Local();
        lc.setId(rs.getInt("lc_id"));
        lc.setNome(rs.getString("lc_nome"));
        lc.setEndereco(rs.getString("lc_endereco"));

        Compromisso cp = new Compromisso();
        cp.setId(rs.getInt("id"));
        cp.setContato(ct);
        cp.setLocal(lc);
        cp.setData(rs.getDate("data").toLocalDate());
        cp.setHora(rs.getTime("hora").toLocalTime());
        cp.setObservacao(rs.getString("observacao"));
        return cp;
    }
}
