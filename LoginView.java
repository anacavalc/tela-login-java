package view;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    // TÍTULO
    JLabel titulo = new JLabel("Sistema de Biblioteca");

    JLabel subtitulo = new JLabel("Faça login para continuar");



    // LABELS
    JLabel nomeLabel = new JLabel("Usuário");

    JLabel senhaLabel = new JLabel("Senha");



    // CAMPOS
    JTextField usuario = new JTextField();

    JPasswordField senha = new JPasswordField();



    // BOTÕES
    JButton entrar = new JButton("ENTRAR");

    JButton tentar = new JButton("LIMPAR");



    // CONSTRUTOR
    public LoginView() {

        // CONFIGURAÇÃO DA JANELA
        setTitle("Login");

        setSize(550, 420);

        setLayout(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);



        // COR DE FUNDO
        getContentPane().setBackground(new Color(18,18,18));



        // TÍTULO
        titulo.setBounds(120, 30, 350, 40);

        titulo.setFont(new Font("SansSerif", Font.BOLD, 30));

        titulo.setForeground(new Color(240,240,240));



        // SUBTÍTULO
        subtitulo.setBounds(0, 70, 550, 20);

        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));

        subtitulo.setForeground(new Color(170,170,170));

        subtitulo.setHorizontalAlignment(SwingConstants.CENTER);



        // LABEL USUÁRIO
        nomeLabel.setBounds(90, 130, 100, 20);

        nomeLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        nomeLabel.setForeground(Color.WHITE);



        // CAMPO USUÁRIO
        usuario.setBounds(90, 155, 350, 40);

        usuario.setFont(new Font("SansSerif", Font.PLAIN, 16));

        usuario.setBackground(new Color(35,35,35));

        usuario.setForeground(Color.WHITE);

        usuario.setCaretColor(Color.WHITE);

        usuario.setBorder(BorderFactory.createLineBorder(
                new Color(70,70,70),2));



        // LABEL SENHA
        senhaLabel.setBounds(90, 220, 100, 20);

        senhaLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        senhaLabel.setForeground(Color.WHITE);



        // CAMPO SENHA
        senha.setBounds(90, 245, 350, 40);

        senha.setFont(new Font("SansSerif", Font.PLAIN, 16));

        senha.setBackground(new Color(35,35,35));

        senha.setForeground(Color.WHITE);

        senha.setCaretColor(Color.WHITE);

        senha.setBorder(BorderFactory.createLineBorder(
                new Color(70,70,70),2));



        // BOTÃO ENTRAR
        entrar.setBounds(90, 320, 170, 45);

        entrar.setFont(new Font("SansSerif", Font.BOLD, 14));

        entrar.setBackground(new Color(0,120,215));

        entrar.setForeground(Color.WHITE);

        entrar.setFocusPainted(false);

        entrar.setBorderPainted(false);



        // BOTÃO LIMPAR
        tentar.setBounds(270, 320, 170, 45);

        tentar.setFont(new Font("SansSerif", Font.BOLD, 14));

        tentar.setBackground(new Color(45,45,45));

        tentar.setForeground(Color.WHITE);

        tentar.setFocusPainted(false);

        tentar.setBorderPainted(false);



        // ADICIONANDO COMPONENTES
        add(titulo);

        add(subtitulo);

        add(nomeLabel);

        add(usuario);

        add(senhaLabel);

        add(senha);

        add(entrar);

        add(tentar);



        // BOTÃO ENTRAR
        entrar.addActionListener(e -> {

            String usuarioCorreto = "admin";

            String senhaCorreta = "123";

            String user = usuario.getText();

            String pass = senha.getText();

            if(user.equals(usuarioCorreto)
                    && pass.equals(senhaCorreta)) {

                new MenuView();

                dispose();

            } else {

                JOptionPane.showMessageDialog(null,
                        "Usuário ou senha incorretos");

            }

        });



        // BOTÃO LIMPAR
        tentar.addActionListener(e -> {

            usuario.setText("");

            senha.setText("");

        });



        // MOSTRAR JANELA
        setVisible(true);

    }

    public static void main(String[] args) {

        new LoginView();

    }

}