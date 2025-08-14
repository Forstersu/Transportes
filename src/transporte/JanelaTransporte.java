package transporte;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class JanelaTransporte extends JFrame {
    private JTextArea areaTexto;

    public JanelaTransporte() {
        setTitle("Sistema de Transporte Público");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 500); // Largura suficiente para todos os botões
        setLocationRelativeTo(null); // Centraliza

        // Área de texto
        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Consolas", Font.PLAIN, 16));
        areaTexto.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JScrollPane scroll = new JScrollPane(areaTexto);

        // Botões
        JButton btnOnibusUrbano = criarBotao("Ônibus Urbano");
        JButton btnOnibusRodoviario = criarBotao("Ônibus Rodoviário");
        JButton btnMetroLinhaAzul = criarBotao("Metrô Linha Azul");
        JButton btnMetroLinhaVerde = criarBotao("Metrô Linha Verde");
        JButton btnTaxiConvencional = criarBotao("Táxi Convencional");
        JButton btnTaxiExecutivo = criarBotao("Táxi Executivo");

        // Ações dos botões
        btnOnibusUrbano.addActionListener((ActionEvent e) -> transportar(new Onibus(50, 80)));
        btnOnibusRodoviario.addActionListener((ActionEvent e) -> transportar(new Onibus(45, 110)));
        btnMetroLinhaAzul.addActionListener((ActionEvent e) -> transportar(new Metro(300, 100)));
        btnMetroLinhaVerde.addActionListener((ActionEvent e) -> transportar(new Metro(350, 120)));
        btnTaxiConvencional.addActionListener((ActionEvent e) -> transportar(new Taxi(4, 120)));
        btnTaxiExecutivo.addActionListener((ActionEvent e) -> transportar(new Taxi(4, 150)));

        // Painel de grade para botões (2 linhas, 3 colunas)
        JPanel painelGrid = new JPanel(new GridLayout(2, 3, 15, 15));
        painelGrid.setBackground(new Color(245, 245, 245));
        painelGrid.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        painelGrid.add(btnOnibusUrbano);
        painelGrid.add(btnOnibusRodoviario);
        painelGrid.add(btnMetroLinhaAzul);
        painelGrid.add(btnMetroLinhaVerde);
        painelGrid.add(btnTaxiConvencional);
        painelGrid.add(btnTaxiExecutivo);

        // Scroll para o painel de botões (caso não caiba tudo na tela)
        JScrollPane scrollBotoes = new JScrollPane(painelGrid);
        scrollBotoes.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollBotoes.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        scrollBotoes.setPreferredSize(new Dimension(800, 150));
        scrollBotoes.setBorder(null);

        // Layout principal
        setLayout(new BorderLayout(15, 15));
        add(scroll, BorderLayout.CENTER);
        add(scrollBotoes, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.BOLD, 14));
        botao.setBackground(new Color(60, 140, 200));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botao.setBackground(new Color(40, 120, 180));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                botao.setBackground(new Color(60, 140, 200));
            }
        });

        return botao;
    }

    private void transportar(Transportavel transporte) {
        areaTexto.append(transporte.transportar() + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JanelaTransporte());
    }
}
