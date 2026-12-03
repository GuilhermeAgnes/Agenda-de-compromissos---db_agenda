package formularios;

import DAO.CompromissoDao;
import DAO.ContatoDao;
import DAO.LocalDao;
import entidades.Compromisso;
import entidades.Contato;
import entidades.Local;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;

public class CadastroCompromisso extends JFrame {

    private static final DateTimeFormatter FMT_DATA
            = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter FMT_HORA = DateTimeFormatter.ofPattern("HH:mm");

    private JComboBox<Contato> cbContato;
    private JComboBox<Local> cbLocal;
    private JFormattedTextField txtData;
    private JFormattedTextField txtHora;
    private JTextArea txaObservacao;
    private JTable tabela;

    public CadastroCompromisso() {
        initComponents();
        carregarCombos();
    }

    private void initComponents() {
        setTitle("Cadastro de Compromisso");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 10, 4, 10);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.gridx = 0;
        c.gridwidth = 2;

        JLabel titulo = new JLabel("Cadastro de Compromisso", SwingConstants.CENTER);
        titulo.setFont(new java.awt.Font("Segoe UI", 0, 24));
        c.gridy = 0;
        add(titulo, c);

        c.gridy = 1;
        add(new JLabel("Selecione o contato"), c);
        cbContato = new JComboBox<>();
        cbContato.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                Object texto = (value instanceof Contato) ? ((Contato) value).getNome() : value;
                return super.getListCellRendererComponent(list, texto, index, isSelected, cellHasFocus);
            }
        });
        c.gridy = 2;
        add(cbContato, c);

        c.gridy = 3;
        add(new JLabel("Selecione o local"), c);
        cbLocal = new JComboBox<>();
        c.gridy = 4;
        add(cbLocal, c);

        c.gridy = 5;
        c.gridwidth = 1;
        add(new JLabel("Data (dd/mm/aaaa)"), c);
        c.gridx = 1;
        add(new JLabel("Hora (hh:mm)"), c);

        txtData = mascara("##/##/####");
        txtHora = mascara("##:##");
        c.gridx = 0;
        c.gridy = 6;
        add(txtData, c);
        c.gridx = 1;
        add(txtHora, c);

        c.gridx = 0;
        c.gridy = 7;
        c.gridwidth = 2;
        add(new JLabel("Observação"), c);
        txaObservacao = new JTextArea(3, 20);
        txaObservacao.setLineWrap(true);
        txaObservacao.setWrapStyleWord(true);
        c.gridy = 8;
        add(new JScrollPane(txaObservacao), c);

        JButton btnGravar = new JButton("Gravar");
        btnGravar.addActionListener(evt -> gravar());
        JButton btnConsultar = new JButton("Consultar");
        btnConsultar.addActionListener(evt -> consultar());
        c.gridwidth = 1;
        c.gridy = 9;
        c.gridx = 0;
        add(btnGravar, c);
        c.gridx = 1;
        add(btnConsultar, c);

        tabela = new JTable(new DefaultTableModel(new Object[][]{},
                new String[]{"Id", "Contato", "Local", "Data", "Hora", "Observação"}));
        c.gridx = 0;
        c.gridy = 10;
        c.gridwidth = 2;
        c.weighty = 1;
        c.fill = GridBagConstraints.BOTH;
        add(new JScrollPane(tabela), c);

        setSize(780, 640);
        setLocationRelativeTo(null);
    }

    private JFormattedTextField mascara(String padrao) {
        try {
            MaskFormatter mf = new MaskFormatter(padrao);
            mf.setPlaceholderCharacter('_');
            return new JFormattedTextField(mf);
        } catch (ParseException ex) {
            throw new IllegalArgumentException(ex);
        }
    }

    private void carregarCombos() {
        try {
            cbContato.removeAllItems();
            for (Contato ct : new ContatoDao().consultar()) {
                cbContato.addItem(ct);
            }
            cbLocal.removeAllItems();
            for (Local lc : new LocalDao().consultar()) {
                cbLocal.addItem(lc);
            }
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }
    }

    private void gravar() {
        Contato contato = (Contato) cbContato.getSelectedItem();
        Local local = (Local) cbLocal.getSelectedItem();

        if (contato == null) {
            JOptionPane.showMessageDialog(rootPane, "Cadastre e selecione um contato");
            return;
        }
        if (local == null) {
            JOptionPane.showMessageDialog(rootPane, "Cadastre e selecione um local");
            return;
        }

        LocalDate data;
        try {
            data = LocalDate.parse(txtData.getText(), FMT_DATA);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(rootPane, "Data inválida. Use o formato dd/mm/aaaa");
            txtData.requestFocus();
            return;
        }

        LocalTime hora;
        try {
            hora = LocalTime.parse(txtHora.getText(), FMT_HORA);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(rootPane, "Hora inválida. Use o formato hh:mm");
            txtHora.requestFocus();
            return;
        }

        Compromisso cp = new Compromisso();
        cp.setContato(contato);
        cp.setLocal(local);
        cp.setData(data);
        cp.setHora(hora);
        cp.setObservacao(txaObservacao.getText().trim());

        if (new CompromissoDao().inserir(cp) != null) {
            JOptionPane.showMessageDialog(rootPane, "Compromisso cadastrado com sucesso");
            txtData.setValue(null);
            txtHora.setValue(null);
            txaObservacao.setText("");
            consultar();
        }
    }

    private void consultar() {
        try {
            List<Compromisso> lista = new CompromissoDao().consultar();
            DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
            modelo.setRowCount(0);
            for (Compromisso cp : lista) {
                modelo.addRow(new Object[]{cp.getId(), cp.getContato().getNome(),
                    cp.getLocal().getNome(), cp.getData().format(FMT_DATA),
                    cp.getHora().format(FMT_HORA), cp.getObservacao()});
            }
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }
    }
}
