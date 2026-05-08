import javax.swing.*;
import java.awt.*;

public class Programa04Resta extends JFrame {

    public Programa04Resta() {
        setTitle("Resta");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        // Layout de 4 filas y 2 columnas
        setLayout(new GridLayout(4, 2, 5, 5));

        // Creación de componentes
        JTextField a = new JTextField();
        JTextField b = new JTextField();
        JLabel r = new JLabel("Resultado: ");
        JButton btn = new JButton("Restar");

        // Evento del botón
        btn.addActionListener(e -> {
            try {
                int num1 = Integer.parseInt(a.getText());
                int num2 = Integer.parseInt(b.getText());
                int resultado = num1 - num2;
                r.setText("Resultado: " + resultado);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor, ingresa números válidos");
            }
        });

        // Agregar componentes al grid
        add(new JLabel("Número 1:")); 
        add(a);
        add(new JLabel("Número 2:")); 
        add(b);
        add(new JLabel("Acción:")); // Espacio para alinear el botón
        add(btn);
        add(new JLabel("Salida:")); // Espacio para alinear el resultado
        add(r);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Programa04Resta());
    }
}