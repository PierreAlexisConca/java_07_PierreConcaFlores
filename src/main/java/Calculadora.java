import javax.swing.*;

public class Calculadora {
    public static void main(String[] args) {
        // Crear la ventana
        JFrame ventana = new JFrame("Calculadora de Conca");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(300, 400);
        ventana.setLayout(null);

        // Campo de texto (pantalla)
        JTextField pantalla = new JTextField();
        pantalla.setBounds(30, 30, 230, 50);
        ventana.add(pantalla);

        // Botón 1
        JButton boton1 = new JButton("1");
        boton1.setBounds(30, 100, 50, 50);
        ventana.add(boton1);

        // Botón 2
        JButton boton2 = new JButton("2");
        boton2.setBounds(90, 100, 50, 50);
        ventana.add(boton2);

        // Botón +
        JButton botonSuma = new JButton("+");
        botonSuma.setBounds(150, 100, 50, 50);
        ventana.add(botonSuma);

        // Botón =
        JButton botonIgual = new JButton("=");
        botonIgual.setBounds(210, 100, 50, 50);
        ventana.add(botonIgual);

        // Botón C (borrar)
        JButton botonClear = new JButton("C");
        botonClear.setBounds(30, 160, 230, 50);
        ventana.add(botonClear);

        // Acción botones números
        boton1.addActionListener(e -> pantalla.setText(pantalla.getText() + "1"));
        boton2.addActionListener(e -> pantalla.setText(pantalla.getText() + "2"));
        botonSuma.addActionListener(e -> pantalla.setText(pantalla.getText() + "+"));

        // Acción botón =
        botonIgual.addActionListener(e -> {
            try {
                String expresion = pantalla.getText();
                if (expresion.contains("+")) {
                    String[] partes = expresion.split("\\+");
                    if (partes.length == 2) {
                        int num1 = Integer.parseInt(partes[0]);
                        int num2 = Integer.parseInt(partes[1]);
                        int resultado = num1 + num2;
                        pantalla.setText(String.valueOf(resultado));
                    }
                }
            } catch (Exception ex) {
                pantalla.setText("Error");
            }
        });

        // Acción botón C (limpiar pantalla)
        botonClear.addActionListener(e -> pantalla.setText(""));

        // Mostrar ventana
        ventana.setVisible(true);
    }
}
