package formularios;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("Agenda");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton btnContato = new JButton("Cadastro de Contato");
        btnContato.addActionListener(evt -> new CadastroContato().setVisible(true));
        JButton btnLocal = new JButton("Cadastro de Local");
        btnLocal.addActionListener(evt -> new CadastroLocal().setVisible(true));
        JButton btnCompromisso = new JButton("Cadastro de Compromisso");
        // cria a tela nova a cada clique para recarregar contatos e locais atualizados
        btnCompromisso.addActionListener(evt -> new CadastroCompromisso().setVisible(true));

        JPanel painel = new JPanel(new GridLayout(3, 1, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        painel.add(btnContato);
        painel.add(btnLocal);
        painel.add(btnCompromisso);
        setContentPane(painel);

        pack();
        setSize(320, getHeight());
        setLocationRelativeTo(null);
    }
}
