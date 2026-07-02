package TelasFront;

import dao.NinjaDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class TelaCadastroNinjas extends JFrame {
    public TelaCadastroNinjas() throws SQLException {
        // Configuracao da janela
        setSize(750, 550);
        setTitle("Cadastro Ninjas");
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

        JLabel janelaTt = new JLabel("Cadastro de Nijnas");
        janelaTt.setFont(new Font("Arial", Font.BOLD, 18));
        janelaTt.setBounds(300, 10, 200, 30);
        janelaTt.setForeground(new Color(113, 0, 148));
        getContentPane().add(janelaTt);

        JPanel caixaDados = new JPanel();
        caixaDados.setLayout(null);
        caixaDados.setBounds(10, 60, 250, 430);
        caixaDados.setBackground(Color.white);
        caixaDados.setBorder(BorderFactory.createLineBorder(new Color(215,86,255), 1));
        getContentPane().add(caixaDados);

        JLabel titulo = new JLabel("Dados do Ninja");
        titulo.setBounds(10,10,150,25);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(new Color(113, 0, 148));
        caixaDados.add(titulo);

        JLabel labelNome = new JLabel("Nome:");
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

        JLabel labelCla = new JLabel("Clã");
        labelCla.setBounds(10,95,150,25);
        labelCla.setFont(new Font("Arial", Font.PLAIN, 14));
        labelCla.setForeground(new Color(113, 0, 148));
        caixaDados.add(labelCla);

        JTextField claPlace = new JTextField();
        claPlace.setBounds(10,120,230,30);
        claPlace.setFont(new Font("Arial", Font.PLAIN, 14));
        claPlace.setForeground(new Color(113, 0, 148));
        claPlace.setBackground(Color.white);
        claPlace.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255),1));
        caixaDados.add(claPlace);

        JLabel labelVila = new JLabel("Vila:");
        labelVila.setBounds(10,150,150,25);
        labelVila.setFont(new Font("Arial", Font.PLAIN, 14));
        labelVila.setForeground(new Color(113, 0, 148));
        caixaDados.add(labelVila);

        JComboBox<String> selectVila = new JComboBox<>();
        selectVila.addItem("Selecione uma vila...");
        selectVila.addItem("Konoha");
        selectVila.addItem("Suna");
        selectVila.addItem("Kiri");
        selectVila.addItem("Kumo");
        selectVila.addItem("Iwa");
        selectVila.setBounds(10,175,230,30);
        selectVila.setFont(new Font("Arial", Font.PLAIN, 14));
        selectVila.setBackground(Color.white);
        selectVila.setForeground(new Color(113, 0, 148));
        selectVila.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255),1));
        caixaDados.add(selectVila);

        JLabel labelRank = new JLabel("Rank (Rank Ninja:");
        labelRank.setBounds(10,205,230,25);
        labelRank.setFont(new Font("Arial", Font.PLAIN, 14));
        labelRank.setForeground(new Color(113, 0, 148));
        caixaDados.add(labelRank);

        JComboBox<String> selectRank = new JComboBox<>();
        selectRank.addItem("Selecione um rank...");
        selectRank.addItem("Genin");
        selectRank.addItem("Chunin");
        selectRank.addItem("Jounin");
        selectRank.addItem("Kage");
        selectRank.setBounds(10,230,230,30);
        selectRank.setBackground(Color.WHITE);
        selectRank.setFont(new Font("Arial", Font.PLAIN, 14));
        selectRank.setForeground(new Color(113, 0, 148));
        selectRank.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255),1));
        caixaDados.add(selectRank);

        JLabel labelChakra = new JLabel("Natureza de Chakra:\n");
        labelChakra.setBounds(10,260,150,25);
        labelChakra.setFont(new Font("Arial", Font.PLAIN, 14));
        caixaDados.add(labelChakra);

        JComboBox<String> selectChakra = new JComboBox<>();
        selectChakra.addItem("Selecione a natureza...");
        selectChakra.addItem("Vento");
        selectChakra.addItem("Raio");
        selectChakra.addItem("Terra");
        selectChakra.addItem("Água");
        selectChakra.addItem("Fogo");
        selectChakra.setBounds(10,285,230,30);
        selectChakra.setBackground(Color.WHITE);
        selectChakra.setFont(new Font("Arial", Font.PLAIN, 14));
        selectChakra.setForeground(new Color(113, 0, 148));
        selectChakra.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255),1));
        caixaDados.add(selectChakra);


        JLabel labelStatus = new JLabel("Status:");
        labelStatus.setBounds(10,315,150,25);
        labelStatus.setFont(new Font("Arial", Font.PLAIN, 14));
        labelStatus.setForeground(new Color(113, 0, 148));
        caixaDados.add(labelStatus);

        JComboBox<String> selectStatus = new JComboBox<>();selectStatus.addItem("Ativo");
        selectStatus.addItem("Inativo");
        selectStatus.addItem("Morto");

        selectStatus.setBounds(10,340,230,30);
        selectStatus.setBackground(Color.WHITE);
        selectStatus.setFont(new Font("Arial", Font.PLAIN, 14));
        selectStatus.setForeground(new Color(113, 0, 148));
        selectStatus.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255),1));
        caixaDados.add(selectStatus);

        JButton botaoAdicionar = new JButton("Adicionar Ninja");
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
                new String[]{"ID", "Nome","Clã", "Vila", "Rank", "Chakra"},
                0
        );

        botaoAdicionar.addActionListener(e -> {
            String nomeDigitado = nome.getText().trim();
            String claDigitado = claPlace.getText().trim();
            String vilaSelecionada = selectVila.getSelectedItem().toString();
            String rankSelecionado = selectRank.getSelectedItem().toString();
            String chakraSelecionado = selectChakra.getSelectedItem().toString();
            String statusSelecionado = selectStatus.getSelectedItem().toString();

            if (nomeDigitado.trim().isEmpty()){
                JOptionPane.showMessageDialog(this, "O nome do ninja é obrigatório");
                return;
            }

            if (!nomeDigitado.matches("^[a-zA-Z0-9À-ÿ].*")) {
                JOptionPane.showMessageDialog(this, "O nome do ninja não pode começar com caracteres especiais!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (claDigitado.trim().isEmpty()){
                JOptionPane.showMessageDialog(this, "O clã do ninja é obrigatório");
                return;
            }

            if (!claDigitado.matches("^[a-zA-Z0-9À-ÿ].*")) {
                JOptionPane.showMessageDialog(this, "O clã do ninja não pode começar com caracteres especiais!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!claDigitado.isEmpty() && !claDigitado.matches("^[a-zA-Z0-9À-ÿ].*")) {
                JOptionPane.showMessageDialog(this, "O clã não pode começar com caracteres especiais!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (selectVila.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Por favor, selecione uma Vila válida!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (selectRank.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Por favor, selecione um Rank válido!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (selectChakra.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Por favor, selecione uma Natureza de Chakra!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            model.Ninja novoNinja = new model.Ninja(nomeDigitado, claDigitado, rankSelecionado, vilaSelecionada, chakraSelecionado, statusSelecionado);
            NinjaDAO dao = new NinjaDAO();

            try {
                boolean sucesso = dao.cadastrarNinja(novoNinja);
                if (sucesso) {
                    JOptionPane.showMessageDialog(this, "Ninja Cadastrada com sucesso","Sucesso", JOptionPane.INFORMATION_MESSAGE);

                    nome.setText("");
                    claPlace.setText("");
                    selectVila.setSelectedIndex(0);
                    selectRank.setSelectedIndex(0);
                    selectChakra.setSelectedIndex(0);
                    selectStatus.setSelectedIndex(0);

                    atualizarTabela(modelo);
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Erro ao cadastrar ninja.", "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
                }
            } catch (exceptions.InsertErrorException | exceptions.ConnectionErrorException ex){
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro de sistema", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        });

        caixaDados.add(botaoAdicionar);

        JPanel caixaTabela = new JPanel(new BorderLayout());
        caixaTabela.setBounds(270, 60, 450, 430);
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

    private void atualizarTabela(DefaultTableModel modelo) throws SQLException {
        modelo.setRowCount(0);
        NinjaDAO dao = new NinjaDAO();
        java.util.List<model.Ninja> listaNinjas = dao.listarNinjas();

        for(model.Ninja n : listaNinjas){
            modelo.addRow(new Object[]{
                    n.getIdNinja(),
                    n.getNome(),
                    n.getCla(),
                    n.getVila(),
                    n.getRankNinja(),
                    n.getNaturezaChakra()
            });
        }
    }



}

