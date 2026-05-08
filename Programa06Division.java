import javax.swing.*;
import java.awt.*;

public class Programa06Division extends JFrame {
    public Programa06Division() {
        setTitle("División");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        // Layout con márgenes internos
        setLayout(new GridLayout(4, 2, 5, 5));

        JTextField a = new JTextField();
        JTextField b = new JTextField();
        JLabel r = new JLabel("Resultado: ");
        JButton btn = new JButton("Dividir");

        btn.addActionListener(e -> {
            try {
                double n1 = Double.parseDouble(a.getText());
                double n2 = Double.parseDouble(b.getText());

                // Validación de división por cero
                if (n2 == 0) {
                    throw new ArithmeticException("División por cero");
                }

                double resultado = n1 / n2;
                r.setText("Resultado: " + resultado);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: Ingrese números válidos");
            } catch (ArithmeticException ex) {
                JOptionPane.showMessageDialog(this, "Error: No se puede dividir por cero");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado");
            }
        });

        // Añadir componentes
        add(new JLabel("  Número 1:")); add(a);
        add(new JLabel("  Número 2:")); add(b);
        add(new JLabel(""));            add(btn); // Espacio vacío y botón
        add(new JLabel(""));            add(r);   // Espacio vacío y resultado

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Programa06Division());
    }
}import javax.swing.*;
import java.awt.*;

public class Programa06Division extends JFrame {
    public Programa06Division() {
        setTitle("División");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        // Layout con márgenes internos
        setLayout(new GridLayout(4, 2, 5, 5));

        JTextField a = new JTextField();
        JTextField b = new JTextField();
        JLabel r = new JLabel("Resultado: ");
        JButton btn = new JButton("Dividir");

        btn.addActionListener(e -> {
            try {
                double n1 = Double.parseDouble(a.getText());
                double n2 = Double.parseDouble(b.getText());

                // Validación de división por cero
                if (n2 == 0) {
                    throw new ArithmeticException("División por cero");
                }

                double resultado = n1 / n2;
                r.setText("Resultado: " + resultado);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: Ingrese números válidos");
            } catch (ArithmeticException ex) {
                JOptionPane.showMessageDialog(this, "Error: No se puede dividir por cero");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado");
            }
        });

        // Añadir componentes
        add(new JLabel("  Número 1:")); add(a);
        add(new JLabel("  Número 2:")); add(b);
        add(new JLabel(""));            add(btn); // Espacio vacío y botón
        add(new JLabel(""));            add(r);   // Espacio vacío y resultado

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Programa06Division());
    }
}