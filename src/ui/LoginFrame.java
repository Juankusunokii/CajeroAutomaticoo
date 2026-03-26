package ui;

import ui.*;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Login");
        setSize(350, 250);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 248, 255)); // Fondo azul claro

        setLayout(new BorderLayout());

        // Panel superior con título
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(30, 144, 255)); // Azul
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel titleLabel = new JLabel("Iniciar Sesión", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);

        // Panel central con formulario
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(3, 2, 10, 10));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField txtTarjeta = new JTextField();
        JPasswordField txtPin = new JPasswordField();

        JButton btnLogin = createStyledButton("Ingresar");

        formPanel.add(createStyledLabel("Tarjeta:"));
        formPanel.add(txtTarjeta);
        formPanel.add(createStyledLabel("PIN:"));
        formPanel.add(txtPin);
        formPanel.add(new JLabel()); // Espacio vacío
        formPanel.add(btnLogin);

        add(headerPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);

        btnLogin.addActionListener(e -> {
            String num = txtTarjeta.getText();
            String pin = new String(txtPin.getPassword());

            AppSwing.sessionActual = AppSwing.authService.autenticar(
                    num, pin, AppSwing.tarjetas, AppSwing.cuentas
            );

            if (AppSwing.sessionActual != null) {
                dispose();

                String rol = AppSwing.sessionActual.getRol();

                if (rol.equals("CLIENTE")) new MenuClienteFrame();
                else if (rol.equals("ADMIN")) new MenuAdminFrame();
                else new MenuValoresFrame();
            } else {
                JOptionPane.showMessageDialog(this, "Error de login");
            }
        });

        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(30, 144, 255)); // Azul
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(Color.BLACK);
        return label;
    }
}