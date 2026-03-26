package ui;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class MenuAdminFrame extends JFrame {

    public MenuAdminFrame() {
        setTitle("Panel Administrador");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(240, 248, 255)); // Fondo azul claro

        setLayout(new BorderLayout());

        // Panel superior con título
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(30, 144, 255)); // Azul
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel titleLabel = new JLabel("Panel de Administración", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);

        // Panel central con botones
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(10, 1, 8, 8));
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        buttonPanel.add(btn("1. Crear usuario", e -> crearUsuario()));
        buttonPanel.add(btn("2. Crear cuenta", e -> crearCuenta()));
        buttonPanel.add(btn("3. Crear tarjeta", e -> crearTarjeta()));
        buttonPanel.add(btn("4. Listar todo", e -> listarTodo()));
        buttonPanel.add(btn("5. Modificar cuenta", e -> modificarCuenta()));
        buttonPanel.add(btn("6. Activar/Desactivar tarjeta", e -> toggleTarjeta()));
        buttonPanel.add(btn("7. Eliminar usuario", e -> eliminarUsuario()));
        buttonPanel.add(btn("8. Eliminar cuenta", e -> eliminarCuenta()));
        buttonPanel.add(btn("9. Eliminar tarjeta", e -> eliminarTarjeta()));
        buttonPanel.add(btn("10. Salir", e -> salir()));

        add(headerPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // ========================= FUNCIONES =========================

    private void crearUsuario() {
        String id = input("ID:"); 
        String nombre = input("Nombre:");
        String documento = input("Documento:");
        String telefono = input("Teléfono:");
        String contraseña = input("Contraseña:");     
        AppSwing.usuarios.add(new model.Usuario(id, nombre,documento,telefono,contraseña));
        msg("Usuario creado");
    }

    private void crearCuenta() {
        String usuario = input("ID usuario:");
        String cuenta = input("Número cuenta:");
        AppSwing.cuentas.add(new model.Cuenta( cuenta ,usuario, 0, 1000000));
        msg("Cuenta creada");
    }

    private void crearTarjeta() {
        String tarjeta = input("Número tarjeta:");
        String cuenta = input("Cuenta:");
        String pin = input("PIN:");
        String rol = input("Rol (CLIENTE/ADMIN/VALORES):");
        AppSwing.tarjetas.add(new model.Tarjeta(tarjeta ,cuenta, pin,rol));
        msg("Tarjeta creada");
    }

    private void listarTodo() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== USUARIOS ===\n");
        AppSwing.usuarios.forEach(u -> sb.append(u).append("\n"));

        sb.append("\n=== CUENTAS ===\n");
        AppSwing.cuentas.forEach(c -> sb.append(c).append("\n"));

        sb.append("\n=== TARJETAS ===\n");
        AppSwing.tarjetas.forEach(t -> sb.append(t).append("\n"));

        mostrar(sb.toString());
    }

    private void modificarCuenta() {
        String num = input("Cuenta:");
        double limite = Double.parseDouble(input("Nuevo límite:"));

        for (var c : AppSwing.cuentas) {
            if (c.getNumero().equals(num)) {
                c.setLimiteDiario(limite);
                msg("Cuenta modificada");
                return;
            }
        }
        msg("Cuenta no encontrada");
    }

    private void toggleTarjeta() {
        String num = input("Tarjeta:");

        for (var t : AppSwing.tarjetas) {
            if (t.getNumero().equals(num)) {
                t.setActiva(!t.isActiva());
                msg("Estado cambiado");
                return;
            }
        }
        msg("Tarjeta no encontrada");
    }

    private void eliminarUsuario() {
        String id = input("Usuario:");
        AppSwing.usuarios.removeIf(u -> u.getId().equals(id));
        msg("Usuario eliminado");
    }

    private void eliminarCuenta() {
        String id = input("Cuenta:");
        AppSwing.cuentas.removeIf(c -> c.getNumero().equals(id));
        msg("Cuenta eliminada");
    }

    private void eliminarTarjeta() {
        String id = input("Tarjeta:");
        AppSwing.tarjetas.removeIf(t -> t.getNumero().equals(id));
        msg("Tarjeta eliminada");
    }

    private void salir() {
        AppSwing.sessionActual.cerrarSesion();
        dispose();
    }

    // ========================= UI HELPERS =========================

    private JButton btn(String txt, java.awt.event.ActionListener e) {
        JButton b = new JButton(txt);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setBackground(new Color(30,144,255));
        b.setForeground(Color.WHITE);
        b.addActionListener(e);
        return b;
    }

    private String input(String msg) {
        return JOptionPane.showInputDialog(this, msg);
    }

    private void msg(String m) {
        JOptionPane.showMessageDialog(this, m);
    }

    private void mostrar(String t) {
        JTextArea area = new JTextArea(t);
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area));
    }
}