package TelasFront;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class TelaInicial extends JFrame {
    private JButton botaoCadastroNinjas;
    private JButton botaoCadastroMissoes;
    private JButton botaoVincular;
    private JButton botaoTotalizadores;
    private JButton botaoConsultarViews;
    private JLabel Titulo;

    public TelaInicial() {
        // Configuracao da janela
        setSize(600, 450);
        setTitle("Ninjas");
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        componentes();
        setVisible(true);
    }

    private void componentes(){
        Titulo = new JLabel("Menu Principal");
        Titulo.setBounds(200, 40, 300, 40);
        Titulo.setFont(new Font("Arial", Font.BOLD, 25));
        Titulo.setForeground(new Color(115, 2, 150));
        getContentPane().add(Titulo);

        JPanel linha = new JPanel();
        linha.setBounds(190, 80, 200, 2);
        linha.setBackground(new Color(219, 102, 255));
        getContentPane().add(linha);

        botaoCadastroNinjas = new JButton("Cadastro de Ninjas");
        botaoCadastroNinjas.setBounds(20, 120, 250, 60);
        botaoCadastroNinjas.setFont(new Font("Arial", Font.BOLD, 14));
        botaoCadastroNinjas.setForeground(new Color(113, 0, 148));
        botaoCadastroNinjas.setBackground(Color.white);
        botaoCadastroNinjas.setFocusPainted(false);
        botaoCadastroNinjas.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));
        botaoCadastroNinjas.setContentAreaFilled(true);
        botaoCadastroNinjas.setOpaque(true);
        getContentPane().add(botaoCadastroNinjas);

        botaoCadastroNinjas.addActionListener(e -> {
            try {
                new TelaCadastroNinjas();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            dispose();
        });

        botaoCadastroMissoes = new JButton("Cadastro de Missões");
        botaoCadastroMissoes.setBounds(310, 120, 250, 60);
        botaoCadastroMissoes.setFont(new Font("Arial", Font.BOLD, 14));
        botaoCadastroMissoes.setForeground(new Color(113, 0, 148));
        botaoCadastroMissoes.setBackground(Color.white);
        botaoCadastroMissoes.setFocusPainted(false);
        botaoCadastroMissoes.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));
        botaoCadastroMissoes.setContentAreaFilled(true);
        botaoCadastroMissoes.setOpaque(true);
        getContentPane().add(botaoCadastroMissoes);

        botaoCadastroMissoes.addActionListener(e -> {
            try {
                new TelaCadastroMissoes();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            dispose();
        });

        botaoVincular = new JButton("Vincular Ninja x Missão");
        botaoVincular.setBounds(20, 200, 540, 60);
        botaoVincular.setFont(new Font("Arial", Font.BOLD, 14));
        botaoVincular.setForeground(new Color(113, 0, 148));
        botaoVincular.setBackground(Color.white);
        botaoVincular.setFocusPainted(false);
        botaoVincular.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));
        botaoVincular.setContentAreaFilled(true);
        botaoVincular.setOpaque(true);
        getContentPane().add(botaoVincular);

        botaoVincular.addActionListener(e -> {
            new TelaVincular();
            dispose();
        });

        botaoTotalizadores = new JButton("Totalizadores");
        botaoTotalizadores.setBounds(20, 280, 250, 60);
        botaoTotalizadores.setFont(new Font("Arial", Font.BOLD, 14));
        botaoTotalizadores.setForeground(new Color(113, 0, 148));
        botaoTotalizadores.setBackground(Color.white);
        botaoTotalizadores.setFocusPainted(false);
        botaoTotalizadores.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));
        botaoTotalizadores.setContentAreaFilled(true);
        botaoTotalizadores.setOpaque(true);
        getContentPane().add(botaoTotalizadores);

        botaoTotalizadores.addActionListener(e -> {
            new TelaTotalizadores();
            dispose();
        });

        botaoConsultarViews = new JButton("Consultar Views");
        botaoConsultarViews.setBounds(310, 280, 250, 60);
        botaoConsultarViews.setFont(new Font("Arial", Font.BOLD, 14));
        botaoConsultarViews.setForeground(new Color(113, 0, 148));
        botaoConsultarViews.setBackground(Color.white);
        botaoConsultarViews.setFocusPainted(false);
        botaoConsultarViews.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));
        botaoConsultarViews.setContentAreaFilled(true);
        botaoConsultarViews.setOpaque(true);
        getContentPane().add(botaoConsultarViews);

        botaoConsultarViews.addActionListener(e -> {
            new TelaViews();
            dispose();
        });
    }
}


