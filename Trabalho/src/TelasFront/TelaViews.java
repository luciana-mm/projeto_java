package TelasFront;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaViews extends JFrame {

    TelaViews() {
        // Configuracao da janela
        setSize(700, 500);
        setTitle("Ninjas");
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE  );
        componentes();
        setVisible(true);
    }

    private void componentes() {
        JButton botaovoltar = BotaoVoltar.criarBotaoVoltar(this);
        getContentPane().add(botaovoltar);

        JLabel labelView = new JLabel("Consulta:");
        labelView.setBounds(100,10,180,25);
        labelView.setFont(new Font("Arial", Font.BOLD, 14));
        labelView.setForeground(new Color(113, 0, 148));
        getContentPane().add(labelView);

        JComboBox<String> selectView = new JComboBox<>();
        selectView.setBounds(170,10,250,30);
        selectView.setBackground(Color.WHITE);
        selectView.setForeground(Color.BLACK);
        selectView.setFont(new Font("Arial", Font.PLAIN, 14));
        selectView.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));

        selectView.addItem("vw_ninja_missoes");
        selectView.addItem("vw_total_ninjas_por_vila");
        selectView.addItem("vw_missoes_sem_ninjas");
        getContentPane().add(selectView);

        JButton botaoConsultar = new JButton("Consultar View");
        botaoConsultar.setBounds(450, 10, 220, 30);
        botaoConsultar.setFont(new Font("Arial", Font.BOLD, 14));
        botaoConsultar.setBackground(Color.white);
        botaoConsultar.setForeground(new Color(113, 0, 148));
        botaoConsultar.setFocusPainted(false);
        botaoConsultar.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255),1));
        botaoConsultar.setContentAreaFilled(true);
        botaoConsultar.setOpaque(true);
        getContentPane().add(botaoConsultar);

        JPanel caixaTabela = new JPanel(new BorderLayout());
        caixaTabela.setBounds(10, 60, 660, 370);
        caixaTabela.setBackground(Color.WHITE);
        caixaTabela.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));
        getContentPane().add(caixaTabela);

        DefaultTableModel modeloVazio = new DefaultTableModel();
        JTable tabela = new JTable(modeloVazio);

        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.setRowHeight(25);
        tabela.setBackground(Color.WHITE);
        tabela.setForeground(new Color(113, 0, 148));
        tabela.setSelectionBackground(new Color(215, 86, 255));
        tabela.setSelectionForeground(Color.WHITE);
        tabela.setGridColor(new Color(215, 86, 255));

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        caixaTabela.add(scroll, BorderLayout.CENTER);

        botaoConsultar.addActionListener(e -> {
            String viewEscolhida = selectView.getSelectedItem().toString();
            dao.ViewDAO dao = new dao.ViewDAO();

            try {
                DefaultTableModel novoModelo = dao.consultarViewDinamicamente(viewEscolhida);

                tabela.setModel(novoModelo);

                tabela.getTableHeader().setBackground(new Color(113, 0, 148));
                tabela.getTableHeader().setForeground(Color.WHITE);
                tabela.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
                tabela.getTableHeader().setReorderingAllowed(false);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao consultar a View: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

}
