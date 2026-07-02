package TelasFront;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaTotalizadores extends JFrame {
    TelaTotalizadores() {
        // Configuracao da janela
        setSize(700, 500);
        setTitle("Ninjas");
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        componentes();
        setVisible(true);
    }

    private void componentes() {
        JButton botaovoltar = BotaoVoltar.criarBotaoVoltar(this);
        getContentPane().add(botaovoltar);

        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"Indicador", "Quantidade"},
                0
        );

        JButton botaoGerarAtualizar = new JButton("Gerar / Atualizar Totalizadores");
        botaoGerarAtualizar.setBounds(450, 10, 220, 30);
        botaoGerarAtualizar.setFont(new Font("Arial", Font.BOLD, 14));
        botaoGerarAtualizar.setBackground(Color.white);
        botaoGerarAtualizar.setForeground(new Color(113, 0, 148));
        botaoGerarAtualizar.setFocusPainted(false);
        botaoGerarAtualizar.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255),1));
        botaoGerarAtualizar.setContentAreaFilled(true);
        botaoGerarAtualizar.setOpaque(true);

        botaoGerarAtualizar.addActionListener(e -> {
            try {
                dao.TotalizadorDAO totalDAO = new dao.TotalizadorDAO();
                totalDAO.gerarSalvarTotalizadores(); // Calcula e salva no PostgreSQL
                atualizarTabela(modelo); // Atualiza a tela
                JOptionPane.showMessageDialog(this, "Totalizadores gerados e salvos com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao gerar totalizadores: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        getContentPane().add(botaoGerarAtualizar);

        JPanel caixaTabela = new JPanel(new BorderLayout());
        caixaTabela.setBounds(10, 60, 660, 370);
        caixaTabela.setBackground(Color.WHITE);
        caixaTabela.setBorder(
                BorderFactory.createLineBorder(
                        new Color(215, 86, 255), 1
                )
        );
        getContentPane().add(caixaTabela);

        JTable tabela = new JTable(modelo) {
            @Override
            public Component prepareRenderer(
                    javax.swing.table.TableCellRenderer renderer,
                    int row,
                    int column) {

                Component c = super.prepareRenderer(renderer, row, column);

                if (!isRowSelected(row)) {
                    c.setBackground(
                            row % 2 == 0
                                    ? Color.WHITE
                                    : new Color(248, 240, 255)
                    );
                }

                return c;
            }
        };

        tabela.setFont(new Font("Arial", Font.PLAIN, 14));
        tabela.setRowHeight(35);
        tabela.setBackground(Color.WHITE);
        tabela.setForeground(new Color(113, 0, 148));
        tabela.setSelectionBackground(new Color(215, 86, 255));
        tabela.setSelectionForeground(Color.WHITE);
        tabela.setGridColor(new Color(215, 86, 255));

        tabela.getTableHeader().setBackground(new Color(113, 0, 148));
        tabela.getTableHeader().setForeground(Color.WHITE);
        tabela.getTableHeader().setFont(new Font("Arial", Font.BOLD, 15));
        tabela.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer center =
                new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < tabela.getColumnCount(); i++) {
            tabela.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(center);
        }

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);

        caixaTabela.add(scroll, BorderLayout.CENTER);
    }

    private void atualizarTabela(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        dao.TotalizadorDAO totalDAO = new dao.TotalizadorDAO();

        java.util.List<model.Totalizador> totais = totalDAO.listarTotalizadores();

        for (model.Totalizador t : totais) {
            modelo.addRow(new Object[]{
                    t.getDescricao(),
                    t.getQuantidade()
            });
        }
    }
}
