package ui;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class MenuValoresFrame extends JFrame {

    public MenuValoresFrame() {
        setTitle("Panel Valores");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(240, 248, 255)); // Fondo azul claro

        setLayout(new BorderLayout());

        // Panel superior con título
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(30, 144, 255)); // Azul
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel titleLabel = new JLabel("Panel de Valores", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);

        // Panel central con botones
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 1, 10, 10));
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JButton estado = createStyledButton("1. Estado cajero");
        JButton abastecer = createStyledButton("2. Abastecer");
        JButton retirar = createStyledButton("3. Retirar excedentes");
        JButton historial = createStyledButton("4. Historial");
        JButton salir = createStyledButton("5. Salir");

        buttonPanel.add(estado);
        buttonPanel.add(abastecer);
        buttonPanel.add(retirar);
        buttonPanel.add(historial);
        buttonPanel.add(salir);

        add(headerPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        // =========================
        // 1. ESTADO CAJERO
        // =========================
        estado.addActionListener(e -> {
            String info = AppSwing.cajero.toString();
            mostrarTexto("=== ESTADO DEL CAJERO ===\n\n" + info);
        });

        // =========================
        // 2. ABASTECER
        // =========================
        abastecer.addActionListener(e -> {
         try {
            int b100 = pedir("Billetes 100000:");
            int b50  = pedir("Billetes 50000:");
            int b20  = pedir("Billetes 20000:");
            int b10  = pedir("Billetes 10000:");

            Map<Integer, Integer> map = new LinkedHashMap<>();
            map.put(100000, b100);
            map.put(50000, b50);
            map.put(20000, b20);
            map.put(10000, b10);

            AppSwing.transService.abastecer(map);

            JOptionPane.showMessageDialog(this, "Cajero abastecido correctamente");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en datos");
            ex.printStackTrace();
        }
    });

        // =========================
        // 3. RETIRAR EXCEDENTES
        // =========================
        retirar.addActionListener(e -> {
            try {
                int monto = pedir("Monto a retirar del cajero:");

                // ⚠️ Ajusta según tu método real
                AppSwing.transService.retirarExcedentes(monto);

                JOptionPane.showMessageDialog(this, "Excedente retirado");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en retiro");
            }
        });

        // =========================
        // 4. HISTORIAL
        // =========================
        historial.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("=== HISTORIAL ===\n\n");

            for (var m : AppSwing.movimientos) {
                sb.append(m.toString()).append("\n");
            }

            mostrarTexto(sb.toString());
        });

        // =========================
        // 5. SALIR
        // =========================
        salir.addActionListener(e -> {
            AppSwing.sessionActual.cerrarSesion();
            dispose();
        });

        setVisible(true);
    }

    // =========================
    // AUXILIARES
    // =========================
    private int pedir(String msg) {
        String input = JOptionPane.showInputDialog(msg);
        if (input == null || input.isEmpty()) return 0;
        return Integer.parseInt(input);
    }

    private void mostrarTexto(String texto) {
        JTextArea area = new JTextArea(texto);
        area.setEditable(false);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(350,200));

        JOptionPane.showMessageDialog(this, scroll);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(30, 144, 255)); // Azul
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return button;
    }
}