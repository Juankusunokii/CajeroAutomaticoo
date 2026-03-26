package ui;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class ConsignacionFrame extends JFrame {

    public ConsignacionFrame() {
        setTitle("Consignar");
        setSize(350, 400);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 248, 255)); // Fondo azul claro

        setLayout(new BorderLayout());

        // Panel superior con título
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(30, 144, 255)); // Azul
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel titleLabel = new JLabel("Consignación sin Tarjeta", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);

        // Panel central con formulario
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(6, 2, 10, 10));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField cuenta = new JTextField();

        JTextField b100 = new JTextField("0");
        JTextField b50 = new JTextField("0");
        JTextField b20 = new JTextField("0");
        JTextField b10 = new JTextField("0");

        JButton btn = createStyledButton("Consignar");

        formPanel.add(createStyledLabel("Cuenta:"));
        formPanel.add(cuenta);
        formPanel.add(createStyledLabel("100000:"));
        formPanel.add(b100);
        formPanel.add(createStyledLabel("50000:"));
        formPanel.add(b50);
        formPanel.add(createStyledLabel("20000:"));
        formPanel.add(b20);
        formPanel.add(createStyledLabel("10000:"));
        formPanel.add(b10);
        formPanel.add(new JLabel()); // Espacio vacío
        formPanel.add(btn);

        add(headerPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);

        btn.addActionListener(e -> {
            try {
                int v100 = b100.getText().isEmpty() ? 0 : Integer.parseInt(b100.getText());
                int v50 = b50.getText().isEmpty() ? 0 : Integer.parseInt(b50.getText());
                int v20 = b20.getText().isEmpty() ? 0 : Integer.parseInt(b20.getText());
                int v10 = b10.getText().isEmpty() ? 0 : Integer.parseInt(b10.getText());

                Map<Integer, Integer> map = new LinkedHashMap<>();
                map.put(100000, v100);
                map.put(50000, v50);
                map.put(20000, v20);
                map.put(10000, v10);

                AppSwing.transService.consignar(
                        cuenta.getText(),
                        map,
                        AppSwing.cuentas
                );

                JOptionPane.showMessageDialog(this, "Consignación exitosa");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese solo números válidos");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en la consignación");
                ex.printStackTrace();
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