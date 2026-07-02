package TelasFront;

import dao.MissaoDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class TelaCadastroMissoes extends JFrame {

    TelaCadastroMissoes() throws SQLException {
        // Configuracao da janela
        setSize(700, 550);
        setTitle("Missões");
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        componentes();
        setVisible(true);
    }

    private void componentes() throws SQLException {
        JButton botaovoltar = BotaoVoltar.criarBotaoVoltar(this);
        getContentPane().add(botaovoltar);

        JLabel janelaTt = new JLabel("Cadastro de missões");
        janelaTt.setFont(new Font("Arial", Font.BOLD, 18));
        janelaTt.setBounds(300, 10, 200, 30);
        janelaTt.setForeground(Color.white);
        getContentPane().add(janelaTt);

        JPanel caixaDados = new JPanel();
        caixaDados.setLayout(null);
        caixaDados.setBounds(10, 60, 250, 430);
        caixaDados.setBackground(Color.white);
        caixaDados.setBorder(BorderFactory.createLineBorder(new Color(215,86,255), 1));
        getContentPane().add(caixaDados);

        JLabel titulo = new JLabel("Dados da Missão");
        titulo.setBounds(10,10,150,25);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        caixaDados.add(titulo);

        JLabel labelNome = new JLabel("Título:");
        labelNome.setBounds(10,40,150,25);
        labelNome.setFont(new Font("Arial", Font.PLAIN, 14));
        labelNome.setForeground(new Color(113, 0, 148));
        caixaDados.add(labelNome);

        JTextField nome = new JTextField();
        nome.setBounds(10,65,230,30);
        nome.setFont(new Font("Arial", Font.PLAIN, 14));
        nome.setForeground(new Color(113, 0, 148));
        nome.setBackground(Color.white);
        nome.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255),1));
        caixaDados.add(nome);

        JLabel labelCla = new JLabel("Descrição:");
        labelCla.setBounds(10,95,150,25);
        labelCla.setFont(new Font("Arial", Font.PLAIN, 14));
        labelCla.setForeground(new Color(113, 0, 148));
        caixaDados.add(labelCla);

        JTextField claPlace = new JTextField();
        claPlace.setBounds(10,120,230,80);
        claPlace.setFont(new Font("Arial", Font.PLAIN, 14));
        claPlace.setForeground(new Color(113, 0, 148));
        claPlace.setBackground(Color.white);
        claPlace.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255),1));
        caixaDados.add(claPlace);

        JLabel labelRank = new JLabel("Rank (Apenas D, C, B, A, S):");
        labelRank.setBounds(10,205,230,25);
        labelRank.setFont(new Font("Arial", Font.PLAIN, 14));
        labelRank.setForeground(new Color(113, 0, 148));
        caixaDados.add(labelRank);

        JComboBox<String> selectRank = new JComboBox<>();
        selectRank.addItem("Selecione o rank...");
        selectRank.addItem("D");
        selectRank.addItem("C");
        selectRank.addItem("B");
        selectRank.addItem("A");
        selectRank.addItem("S");
        selectRank.setBounds(10,230,230,30);
        selectRank.setBackground(Color.WHITE);
        selectRank.setFont(new Font("Arial", Font.PLAIN, 14));
        selectRank.setForeground(new Color(113, 0, 148));
        selectRank.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255),1));
        caixaDados.add(selectRank);

        JLabel labelChakra = new JLabel("Vila Origem:");
        labelChakra.setBounds(10,260,150,25);
        labelChakra.setFont(new Font("Arial", Font.PLAIN, 14));
        caixaDados.add(labelChakra);

        JComboBox<String> selectVilaOrigem = new JComboBox<>();
        selectVilaOrigem.addItem("Selecione a vila...");
        selectVilaOrigem.addItem("Konoha");
        selectVilaOrigem.addItem("Suna");
        selectVilaOrigem.addItem("Kiri");
        selectVilaOrigem.addItem("Kumo");
        selectVilaOrigem.addItem("Iwa");
        selectVilaOrigem.setBounds(10,285,230,30);
        selectVilaOrigem.setBackground(Color.WHITE);
        selectVilaOrigem.setFont(new Font("Arial", Font.PLAIN, 14));
        selectVilaOrigem.setForeground(new Color(113, 0, 148));
        selectVilaOrigem.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255),1));
        caixaDados.add(selectVilaOrigem);


        JLabel labelStatus = new JLabel("Status:");
        labelStatus.setBounds(10,315,150,25);
        labelStatus.setFont(new Font("Arial", Font.PLAIN, 14));
        labelStatus.setForeground(new Color(113, 0, 148));
        caixaDados.add(labelStatus);

        JComboBox<String> selectStatus = new JComboBox<>();
        selectStatus.addItem("Aberta");
        selectStatus.addItem("Em andamento");
        selectStatus.addItem("Concluída");
        selectStatus.addItem("Falhou");
        selectStatus.setBounds(10,340,230,30);
        selectStatus.setBackground(Color.WHITE);
        selectStatus.setFont(new Font("Arial", Font.PLAIN, 14));
        selectStatus.setForeground(new Color(113, 0, 148));
        selectStatus.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255),1));
        caixaDados.add(selectStatus);

        JButton botaoAdicionar = new JButton("Adicionar Missão");
        botaoAdicionar.setBounds(10, 385, 230, 30);
        botaoAdicionar.setFont(new Font("Arial", Font.BOLD, 14));
        botaoAdicionar.setBackground(new Color(246, 226, 252));
        botaoAdicionar.setForeground(new Color(113, 0, 148));
        botaoAdicionar.setFocusPainted(false);
        botaoAdicionar.setBorder(
                BorderFactory.createLineBorder(
                        new Color(215, 86, 255), 1
                )
        );
        botaoAdicionar.setContentAreaFilled(true);
        botaoAdicionar.setOpaque(true);

        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"ID", "Missão", "Descriçao", "Rank", "Vila Origem", "Status"},
                0
        );
        botaoAdicionar.addActionListener( e -> {
            String missaoDigitada = nome.getText().trim();
            String claDigitado = claPlace.getText().trim();;
            String rank = selectRank.getSelectedItem().toString();
            String vilaOrigem = selectVilaOrigem.getSelectedItem().toString();
            String status =  selectStatus.getSelectedItem().toString();

            if (missaoDigitada.isEmpty()){
                JOptionPane.showMessageDialog(this, "O nome da missão é obrigatório!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!missaoDigitada.matches("^[a-zA-Z0-9À-ÿ].*")) {
                JOptionPane.showMessageDialog(this, "O título da missão não pode começar com caracteres especiais!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!claDigitado.isEmpty() && !claDigitado.matches("^[a-zA-Z0-9À-ÿ].*")) {
                JOptionPane.showMessageDialog(this, "A descrição não pode começar com caracteres especiais!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (selectRank.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Por favor, selecione um Rank válido (D, C, B, A, S)!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (selectVilaOrigem.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Por favor, selecione uma Vila de Origem válida!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            model.Missao novaMissao = new model.Missao(missaoDigitada, claDigitado, rank, vilaOrigem, status);
            MissaoDAO dao = new MissaoDAO();

            try {
                boolean sucesso = dao.cadastrarMissao(novaMissao);
                if (sucesso) {
                    nome.setText("");
                    claPlace.setText("");
                    selectRank.setSelectedIndex(0);
                    selectVilaOrigem.setSelectedIndex(0);
                    selectStatus.setSelectedIndex(0);

                    atualizarTabela(modelo);
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Erro ao cadastrar missão.", "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
                }
            }catch (exceptions.InsertErrorException | exceptions.ConnectionErrorException ex){
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro de sistema", JOptionPane.ERROR_MESSAGE);
            }catch (SQLException ex) {
                throw  new RuntimeException(ex);
            }
        });

        caixaDados.add(botaoAdicionar);

        JPanel caixaTabela = new JPanel(new BorderLayout());
        caixaTabela.setBounds(270, 60, 400, 430);
        caixaTabela.setBackground(Color.WHITE);
        caixaTabela.setBorder(
                BorderFactory.createLineBorder(
                        new Color(215,86,255), 1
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
        javax.swing.table.DefaultTableCellRenderer center =
                new javax.swing.table.DefaultTableCellRenderer();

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

    private void  atualizarTabela(DefaultTableModel modelo) throws SQLException {
        modelo.setRowCount(0);
        MissaoDAO dao = new MissaoDAO();
        java.util.List<model.Missao> missaoList = dao.ListarMissoes();
        for (model.Missao missao : missaoList) {
            modelo.addRow(new Object[]{
                    missao.getIdMissao(),
                    missao.getTituloMissao(),
                    missao.getDescricao(),
                    missao.getRankMissao(),
                    missao.getVilaOrigem(),
                    missao.getStatus()
            });
        }
    }

}


