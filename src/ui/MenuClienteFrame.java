package ui;

import javax.swing.*;
import java.awt.*;

public class MenuClienteFrame extends JFrame {

    public MenuClienteFrame() {
        setTitle("Cliente");
        setSize(400, 350);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 248, 255)); // Fondo azul claro

        setLayout(new BorderLayout());

        // Panel superior con título
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(30, 144, 255)); // Azul
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel titleLabel = new JLabel("Menú Cliente", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);

        // Panel central con botones
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 1, 10, 10));
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JButton saldo = createStyledButton("Consultar saldo");
        JButton retirar = createStyledButton("Retirar");
        JButton transferir = createStyledButton("Transferir");
        JButton movimientos = createStyledButton("Movimientos");
        JButton salir = createStyledButton("Salir");

        buttonPanel.add(saldo);
        buttonPanel.add(retirar);
        buttonPanel.add(transferir);
        buttonPanel.add(movimientos);
        buttonPanel.add(salir);

        add(headerPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        saldo.addActionListener(e -> {
            double s = AppSwing.transService
                    .consultarSaldo(AppSwing.sessionActual.getCuenta());

            JOptionPane.showMessageDialog(this, "Saldo: $" + s);
        });

        retirar.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Monto:");
            int monto = Integer.parseInt(input);

            AppSwing.transService.retirar(AppSwing.sessionActual, monto);
        });

        transferir.addActionListener(e -> {
            String destino = JOptionPane.showInputDialog("Cuenta destino:");
            String montoStr = JOptionPane.showInputDialog("Monto:");
            double monto = Double.parseDouble(montoStr);

            AppSwing.transService.transferir(
                    AppSwing.sessionActual,
                    destino,
                    monto,
                    AppSwing.cuentas
            );
        });

        movimientos.addActionListener(e -> {
            var lista = AppSwing.transService
                    .consultarMovimientos(AppSwing.sessionActual.getCuenta());

            StringBuilder sb = new StringBuilder();
            for (var m : lista) sb.append(m).append("\n");

            JOptionPane.showMessageDialog(this, sb.toString());
        });

        salir.addActionListener(e -> {
            AppSwing.sessionActual.cerrarSesion();
            dispose();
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
}