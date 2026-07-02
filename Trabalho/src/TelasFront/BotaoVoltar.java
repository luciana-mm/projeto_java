package TelasFront;
import javax.swing.*;
import java.awt.*;

public class BotaoVoltar {

    public static JButton criarBotaoVoltar(JFrame telaAtual) {
        JButton botaoVoltar = new JButton("Voltar");
        botaoVoltar.setBounds(10, 10, 80, 30);
        botaoVoltar.setFont(new Font("Arial", Font.BOLD, 14));
        botaoVoltar.setBackground(Color.WHITE);
        botaoVoltar.setForeground(new Color(113, 0, 148));
        botaoVoltar.setFocusPainted(false);
        botaoVoltar.setBorder(BorderFactory.createLineBorder(new Color(215, 86, 255), 1));
        botaoVoltar.setContentAreaFilled(true);
        botaoVoltar.setOpaque(true);

        botaoVoltar.addActionListener(e -> {
            new TelaInicial().setVisible(true);
            telaAtual.dispose();
        });

        return botaoVoltar;
    }
}
