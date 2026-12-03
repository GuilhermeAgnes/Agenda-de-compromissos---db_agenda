package formularios;

import DAO.LocalDao;
import entidades.Local;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class CadastroLocal extends JFrame {

    private JTextField txtNome;
    private JTextField txtEndereco;
    private JTextField txtResponsavel;
    private JTextField txtCelular;
    private JTextField txtEmail;
    private JTable tabela;

    public CadastroLocal() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Cadastro de Local");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 10, 4, 10);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.gridx = 0;
        c.gridwidth = 2;

        JLabel titulo = new JLabel("Cadastro de Local", SwingConstants.CENTER);
        titulo.setFont(new java.awt.Font("Segoe UI", 0, 24));
        c.gridy = 0;
        add(titulo, c);

        txtNome = campo("Informe o nome do local", 1, c);
        txtEndereco = campo("Informe o endereço", 3, c);
        txtResponsavel = campo("Informe o nome do responsável", 5, c);
        txtCelular = campo("Informe o celular do responsável", 7, c);
        txtEmail = campo("Informe o email do responsável", 9, c);

        JButton btnGravar = new JButton("Gravar");
        btnGravar.addActionListener(evt -> gravar());
        JButton btnConsultar = new JButton("Consultar");
        btnConsultar.addActionListener(evt -> consultar());

        c.gridwidth = 1;
        c.gridy = 11;
        c.gridx = 0;
        add(btnGravar, c);
        c.gridx = 1;
        add(btnConsultar, c);

        tabela = new JTable(new DefaultTableModel(new Object[][]{},
                new String[]{"Id", "Local", "Endereço", "Responsável", "Celular", "Email"}));
        c.gridx = 0;
        c.gridy = 12;
        c.gridwidth = 2;
        c.weighty = 1;
        c.fill = GridBagConstraints.BOTH;
        add(new JScrollPane(tabela), c);

        setSize(780, 620);
        setLocationRelativeTo(null);
    }

    private JTextField campo(String rotulo, int linha, GridBagConstraints c) {
        c.gridy = linha;
        add(new JLabel(rotulo), c);
        JTextField txt = new JTextField();
        c.gridy = linha + 1;
        add(txt, c);
        return txt;
    }

    private void gravar() {
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "O nome do local deve ser informado");
            return;
        }

        Local lc = new Local();
        lc.setNome(txtNome.getText().trim());
        lc.setEndereco(txtEndereco.getText().trim());
        lc.setNomeResponsavel(txtResponsavel.getText().trim());
        lc.setCelularResponsavel(txtCelular.getText().trim());
        lc.setEmailResponsavel(txtEmail.getText().trim());

        if (new LocalDao().inserir(lc) != null) {
            JOptionPane.showMessageDialog(rootPane, "Local cadastrado com sucesso");
            txtNome.setText("");
            txtEndereco.setText("");
            txtResponsavel.setText("");
            txtCelular.setText("");
            txtEmail.setText("");
            txtNome.requestFocus();
            consultar();
        }
    }

    private void consultar() {
        try {
            List<Local> locais = new LocalDao().consultar();
            DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
            modelo.setRowCount(0);
            for (Local lc : locais) {
                modelo.addRow(new Object[]{lc.getId(), lc.getNome(), lc.getEndereco(),
                    lc.getNomeResponsavel(), lc.getCelularResponsavel(), lc.getEmailResponsavel()});
            }
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }
    }
}
