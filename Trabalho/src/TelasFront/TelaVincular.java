package TelasFront;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaVincular extends JFrame {
    TelaVincular() {
        // Configuracao da janela
        setSize(700, 500);
        setTitle("Ninjas");
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.white);
        componentes();
        setVisible(true);
    }

    private void componentes() {
        JButton botaovoltar = BotaoVoltar.criarBotaoVoltar(this);
        getContentPane().add(botaovoltar);

        JPanel caixaDados = new JPanel();
        caixaDados.setLayout(null);
        caixaDados.setBounds(10, 50, 660, 80);
        caixaDados.setBackground(Color.white);
        caixaDados.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));
        getContentPane().add(caixaDados);

        JLabel labelNinja = new JLabel("Selecionar Ninja");
        labelNinja.setBounds(10,10,180,25);
        labelNinja.setFont(new Font("Arial", Font.PLAIN, 14));
        labelNinja.setForeground(new Color(113, 0, 148));
        caixaDados.add(labelNinja);

        JComboBox<model.Ninja> selectNinja = new JComboBox<>();
        selectNinja.setBounds(10,35,160,30);
        selectNinja.setBackground(Color.WHITE);
        selectNinja.setForeground(Color.BLACK);
        selectNinja.setFont(new Font("Arial", Font.PLAIN, 14));
        selectNinja.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));
        try {
            dao.NinjaDAO ninjaDAO = new dao.NinjaDAO();
            for (model.Ninja n : ninjaDAO.listarNinjas()) {
                selectNinja.addItem(n);
            }
        } catch (Exception e) {
            System.out.println("Erro ao carregar ninjas: " + e.getMessage());
        }
        caixaDados.add(selectNinja);

        JLabel labelMissao = new JLabel("Selecionar Missão");
        labelMissao.setBounds(180 ,10,180,25);
        labelMissao.setFont(new Font("Arial", Font.PLAIN, 14));
        labelMissao.setForeground(new Color(113, 0, 148));
        caixaDados.add(labelMissao);

        JComboBox<model.Missao> selectMissao = new JComboBox<>();
        selectMissao.setBounds(180,35,160,30);
        selectMissao.setBackground(Color.WHITE);
        selectMissao.setForeground(Color.BLACK);
        selectMissao.setFont(new Font("Arial", Font.PLAIN, 14));
        selectMissao.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));
        dao.MissaoDAO missaoDAO = new dao.MissaoDAO();
        for (model.Missao m : missaoDAO.ListarMissoes()) {
            selectMissao.addItem(m);
        }
        caixaDados.add(selectMissao);

        JLabel labelFuncao = new JLabel("Função");
        labelFuncao.setBounds(350,10,180,25);
        labelFuncao.setFont(new Font("Arial", Font.PLAIN, 14));
        labelFuncao.setForeground(new Color(113, 0, 148));
        caixaDados.add(labelFuncao);

        JComboBox<String> selectFuncao = new JComboBox<>();
        selectFuncao.setBounds(350,35,130,30);
        selectFuncao.setBackground(Color.WHITE);
        selectFuncao.setForeground(Color.BLACK);
        selectFuncao.setFont(new Font("Arial", Font.PLAIN, 14));
        selectFuncao. setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));
        selectFuncao.addItem("Líder");
        selectFuncao.addItem("Ataque");
        selectFuncao.addItem("Suporte");
        selectFuncao.addItem("Sensorial");
        selectFuncao.addItem("Médico");
        selectFuncao.addItem("Defesa");
        caixaDados.add(selectFuncao);

        JButton botaoAddVinculo = new JButton("Adicionar Vínculo");
        botaoAddVinculo.setBounds(500, 35, 140, 30);
        botaoAddVinculo.setFont(new Font("Arial", Font.BOLD, 14));
        botaoAddVinculo.setBackground(new Color(246, 226, 252));
        botaoAddVinculo.setForeground(new Color(113, 0, 148));
        botaoAddVinculo.setFocusPainted(false);
        botaoAddVinculo.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));
        botaoAddVinculo.setContentAreaFilled(true);
        botaoAddVinculo.setOpaque(true);

        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"ID", "Ninja", "Missão", "Função"},
                0
        );

        botaoAddVinculo.addActionListener(e -> {
            // Pegamos o OBJETO selecionado e convertemos
            model.Ninja ninjaEscolhido = (model.Ninja) selectNinja.getSelectedItem();
            model.Missao missaoEscolhida = (model.Missao) selectMissao.getSelectedItem();
            String funcaoEscolhida = selectFuncao.getSelectedItem().toString();

            if (ninjaEscolhido == null || missaoEscolhida == null) {
                JOptionPane.showMessageDialog(this, "Selecione um ninja e uma missão!");
                return;
            }

            try {
                // 1. PASSA PELA REGRA DE NEGÓCIO DO SERVICE!
                service.VincularService servico = new service.VincularService();
                servico.validarVinculo(ninjaEscolhido.getRankNinja(), missaoEscolhida.getRankMissao());

                // 2. SE O SERVICE DEIXOU PASSAR, A GENTE SALVA NO BANCO!
                model.Vincular novoVinculo = new model.Vincular(
                        ninjaEscolhido.getIdNinja(),
                        missaoEscolhida.getIdMissao(),
                        funcaoEscolhida
                );

                dao.VincularDAO daoVinculo = new dao.VincularDAO();
                if (daoVinculo.cadastrarVinculo(novoVinculo)) {
                    JOptionPane.showMessageDialog(this, "Vínculo criado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);

                    atualizarTabela(modelo);
                }

            } catch (exceptions.InsertErrorException ex) {
                // Se for barrado pelo Service ou pelo Banco de Dados, avisa o usuário
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            } catch (exceptions.ConnectionErrorException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro de Conexão", JOptionPane.ERROR_MESSAGE);
            }
        });
        caixaDados.add(botaoAddVinculo);


        JPanel caixaTabela = new JPanel(new BorderLayout());
        caixaTabela.setBounds(10, 140, 660, 310);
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

        atualizarTabela(modelo);

        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.setRowHeight(25);
        tabela.setBackground(Color.WHITE);
        tabela.setForeground(new Color(113, 0, 148));
        tabela.setSelectionBackground(new Color(215, 86, 255));
        tabela.setSelectionForeground(Color.WHITE);
        tabela.setGridColor(new Color(215, 86, 255));

        tabela.getTableHeader().setBackground(new Color(113, 0, 148));
        tabela.getTableHeader().setForeground(Color.WHITE);
        tabela.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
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
        dao.VincularDAO daoVinculo = new dao.VincularDAO();
        java.util.List<Object[]> listaVinculos = daoVinculo.listarVinculosParaTabela();

        for (Object[] linha : listaVinculos) {
            modelo.addRow(linha);
        }
    }

}
