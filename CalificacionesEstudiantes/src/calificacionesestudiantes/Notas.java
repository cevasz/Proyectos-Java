package calificacionesestudiantes;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Notas extends javax.swing.JFrame {

    public JLabel Titulo, Nombre, Semestre, Nota1, Nota2, Nota3;
    public JTextField Caja1, Caja2, Caja3, Caja4, Caja5;
    public JButton Ingresar, Limpiar;
    private JTable Tabla;
    private DefaultTableModel Modelo;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Notas.class.getName());

    public Notas() {
        initComponents();

        getContentPane().setBackground(Color.white);
        setTitle("REGISTRO ESTUDIANTES");
        setLocationRelativeTo(null);
        setSize(800, 900);
        setResizable(false);

        //LABEL TITULO
        Titulo = new JLabel();
        Titulo.setText("REGISTRO ESTUDIANTES");
        Titulo.setBounds(175, 1, 380, 160);
        Titulo.setFont(new Font("Artifakt Element Heavy", 30, 30));
        add(Titulo);

        //LABEL TITULO
        Nombre = new JLabel();
        Nombre.setText("NOMBRE");
        Nombre.setBounds(70, 110, 120, 70);
        Nombre.setFont(new Font("Artifakt Element Heavy", 35, 22));
        add(Nombre);

        Semestre = new JLabel();
        Semestre.setText("SEMESTRE");
        Semestre.setBounds(70, 180, 150, 70);
        Semestre.setFont(new Font("Artifakt Element Heavy", 35, 22));
        add(Semestre);

        Nota1 = new JLabel();
        Nota1.setText("NOTA 1");
        Nota1.setBounds(70, 250, 120, 70);
        Nota1.setFont(new Font("Artifakt Element Heavy", 35, 22));
        add(Nota1);

        Nota2 = new JLabel();
        Nota2.setText("NOTA 2");
        Nota2.setBounds(70, 320, 120, 70);
        Nota2.setFont(new Font("Artifakt Element Heavy", 35, 22));
        add(Nota2);

        Nota3 = new JLabel();
        Nota3.setText("NOTA 3");
        Nota3.setBounds(70, 390, 120, 70);
        Nota3.setFont(new Font("Artifakt Element Heavy", 35, 22));
        add(Nota3);

        //CAJAS DE TEXTO
        Caja1 = new JTextField();
        Caja1.setBounds(200, 130, 150, 30);
        add(Caja1);

        Caja2 = new JTextField();
        Caja2.setBounds(200, 200, 150, 30);
        add(Caja2);

        Caja3 = new JTextField();
        Caja3.setBounds(200, 270, 150, 30);
        add(Caja3);

        Caja4 = new JTextField();
        Caja4.setBounds(200, 340, 150, 30);
        add(Caja4);

        Caja5 = new JTextField();
        Caja5.setBounds(200, 410, 150, 30);
        add(Caja5);

        //BOTONES
        Ingresar = new JButton();
        Ingresar.setText("INGRESAR");
        Ingresar.setForeground(Color.BLUE);
        Ingresar.setBounds(190, 500, 120, 30);
        add(Ingresar);

        //BOTON EVENTO
        Ingresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nom = Caja1.getText().trim();
                String sem = Caja2.getText().trim();
                double n1, n2, n3;

                try {
                    if (nom.isEmpty() || sem.isEmpty()) {
                        throw new IllegalArgumentException("Escriba el nombre y el semestre.");
                    }
                    n1 = Estudiantes.leerNota(Caja3.getText());
                    n2 = Estudiantes.leerNota(Caja4.getText());
                    n3 = Estudiantes.leerNota(Caja5.getText());
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(Notas.this, ex.getMessage(), "Revise los datos", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                Estudiantes e1 = new Estudiantes(nom, sem, n1, n2, n3);
                
                double prom = e1.determinarPromedio();
                String estado = e1.determinarEstado();

                 Modelo.addRow(new Object[]{nom, sem, n1, n2, n3, String.format("%.2f", prom), estado});
                
                
            }
        });
        
        

        Limpiar = new JButton();
        Limpiar.setText("LIMPIAR");
        Limpiar.setForeground(Color.BLUE);
        Limpiar.setBounds(350, 500, 120, 30);
        add(Limpiar);
        
        Limpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Caja1.setText("");
                Caja2.setText("");
                Caja3.setText("");
                Caja4.setText("");
                Caja5.setText("");
                Caja1.requestFocus();
               
            }
        });
        

        //TABLA
        Modelo = new DefaultTableModel();
        Modelo.addColumn("NOMBRE");
        Modelo.addColumn("SEMESTRE");
        Modelo.addColumn("NOTA1");
        Modelo.addColumn("NOTA2");
        Modelo.addColumn("NOTA3");
        Modelo.addColumn("PROMEDIO");
        Modelo.addColumn("ESTADO");

        Tabla = new JTable();
        JScrollPane scroll = new JScrollPane(Tabla);
        scroll.setBounds(50, 560, 590, 200);
        add(scroll);

        Tabla.setModel(Modelo);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new Notas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
