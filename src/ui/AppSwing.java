package ui;


import model.*;
import service.*;
import javax.swing.*;
import java.util.*;
import java.io.File;
import ui.*;

public class AppSwing {

    public static List<Usuario> usuarios;
    public static List<Cuenta> cuentas;
    public static List<Tarjeta> tarjetas;
    public static List<Movimiento> movimientos;

    public static Cajero cajero;
    public static AutenticacionService authService;
    public static TransaccionService transService;

    public static Session sessionActual;

    public static FileManager fm;

    public static void main(String[] args) {

        fm = new FileManager("data");
        new File("data").mkdirs();

        usuarios = fm.cargarUsuarios();
        cuentas = fm.cargarCuentas();
        tarjetas = fm.cargarTarjetas();
        movimientos = fm.cargarMovimientos();

        cajero = new Cajero();
        authService = new AutenticacionService();
        transService = new TransaccionService(cajero, movimientos);

       
        SwingUtilities.invokeLater(() -> new MainFrame());
    }
}
