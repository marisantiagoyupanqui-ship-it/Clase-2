import javax.swing.*;

public class Programa02BotonMensaje extends JFrame {

    public Programa02BotonMensaje() {
        // Configuración de la ventana
        setTitle("Botón con mensaje");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Creación del botón
        JButton boton = new JButton("Haz clic");

        // Acción al presionar el botón
        boton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Hola desde Swing");
        });

        // Agregar el botón a la ventana
        add(boton);

        // Hacer visible la ventana
        setVisible(true);
    }

    public static void main(String[] args) {
        // Corrección: se añade el nombre de la clase después de 'new'
        SwingUtilities.invokeLater(() -> new Programa02BotonMensaje());
    }
}