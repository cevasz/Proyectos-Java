package focusup;

import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Map;
import java.util.TreeMap;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;

public class focusup extends javax.swing.JFrame {

    private static final Color FONDO = new Color(0x0F172A);
    private static final Color PANEL = new Color(0x1E293B);
    private static final Color BORDE = new Color(0x334155);
    private static final Color ACENTO = new Color(0x6366F1);
    private static final Color TEXTO = new Color(0xF1F5F9);
    private static final Color TEXTO_SEC = new Color(0x94A3B8);
    // Estricto: 31/02 es un error, no el 28 de febrero.
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private GestorTareas gestor = new GestorTareas();
    private DefaultTableModel modeloProximas;

    public focusup() {
    initComponents();

    getContentPane().setLayout(new java.awt.BorderLayout());
    getContentPane().add(barraProgreso, java.awt.BorderLayout.CENTER);

    aplicarEstilo();

    modeloProximas = (DefaultTableModel) tablasProximas.getModel();

    LocalDate fechaHoy = LocalDate.now();
    lblFecha.setText(fechaHoy.format(FORMATO));

    actualizarDashboard();

    this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
}

    private void actualizarDashboard() {

        int pendientes = gestor.pendientes();
        int completadas = gestor.completadas();
        int porcentaje = gestor.progreso();

        lblNumPendientes.setText(String.valueOf(pendientes));
        lblNumCompletadas.setText(String.valueOf(completadas));
        lblPorcentaje.setText(porcentaje + "%");
        jProgressBar1.setMinimum(0);
        jProgressBar1.setMaximum(100);
        jProgressBar1.setValue(porcentaje);

        actualizarTablaProximas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        barraProgreso = new javax.swing.JPanel();
        panelInicio = new javax.swing.JPanel();
        btnInicio = new javax.swing.JButton();
        btnMisTareas = new javax.swing.JButton();
        btnCalendario = new javax.swing.JButton();
        btnEstadisticas = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        btnNuevaT = new javax.swing.JButton();
        lblBienvenida1 = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        lblTituloPendientes = new javax.swing.JLabel();
        lblNumCompletadas = new javax.swing.JLabel();
        lblTituloCompletadas1 = new javax.swing.JLabel();
        lblNumPendientes = new javax.swing.JLabel();
        lblTituloProgreso = new javax.swing.JLabel();
        lblPorcentaje = new javax.swing.JLabel();
        jProgressBar1 = new javax.swing.JProgressBar();
        lblProximas = new javax.swing.JLabel();
        scrollProximas = new javax.swing.JScrollPane();
        tablasProximas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(0, 0, 0));

        barraProgreso.setBackground(new java.awt.Color(15, 23, 42));
        barraProgreso.setForeground(new java.awt.Color(0, 0, 153));

        panelInicio.setBackground(new java.awt.Color(37, 58, 98));

        btnInicio.setForeground(new java.awt.Color(255, 255, 255));
        btnInicio.setText("Inicio");
        btnInicio.setContentAreaFilled(false);
        btnInicio.setFocusPainted(false);
        btnInicio.addActionListener(this::btnInicioActionPerformed);

        btnMisTareas.setForeground(new java.awt.Color(255, 255, 255));
        btnMisTareas.setText("Mis tareas");
        btnMisTareas.setContentAreaFilled(false);
        btnMisTareas.setFocusPainted(false);
        btnMisTareas.addActionListener(this::btnMisTareasActionPerformed);

        btnCalendario.setForeground(new java.awt.Color(255, 255, 255));
        btnCalendario.setText("Calendario");
        btnCalendario.setContentAreaFilled(false);
        btnCalendario.setFocusPainted(false);
        btnCalendario.addActionListener(this::btnCalendarioActionPerformed);

        btnEstadisticas.setForeground(new java.awt.Color(255, 255, 255));
        btnEstadisticas.setText("Estadísticas");
        btnEstadisticas.setContentAreaFilled(false);
        btnEstadisticas.setFocusPainted(false);
        btnEstadisticas.addActionListener(this::btnEstadisticasActionPerformed);

        javax.swing.GroupLayout panelInicioLayout = new javax.swing.GroupLayout(panelInicio);
        panelInicio.setLayout(panelInicioLayout);
        panelInicioLayout.setHorizontalGroup(
            panelInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInicioLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(btnMisTareas)
                        .addComponent(btnInicio))
                    .addComponent(btnCalendario, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnEstadisticas, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        panelInicioLayout.setVerticalGroup(
            panelInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInicioLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnInicio)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnMisTareas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCalendario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEstadisticas)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(53, 82, 165));

        lblLogo.setFont(new java.awt.Font("Verdana", 3, 8)); // NOI18N
        lblLogo.setForeground(new java.awt.Color(204, 204, 255));
        lblLogo.setText("FocusUp");

        lblSubtitulo.setFont(new java.awt.Font("Verdana", 0, 8)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(204, 204, 255));
        lblSubtitulo.setText("Organizador académico");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblLogo, javax.swing.GroupLayout.DEFAULT_SIZE, 21, Short.MAX_VALUE)
                    .addComponent(lblSubtitulo))
                .addContainerGap())
        );

        btnNuevaT.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnNuevaT.setForeground(new java.awt.Color(255, 255, 255));
        btnNuevaT.setText("+ Nueva Tarea");
        btnNuevaT.setContentAreaFilled(false);
        btnNuevaT.addActionListener(this::btnNuevaTActionPerformed);

        lblBienvenida1.setFont(new java.awt.Font("Arial", 1, 36)); // NOI18N
        lblBienvenida1.setForeground(new java.awt.Color(204, 204, 255));
        lblBienvenida1.setText("Bienvenido a Focus");

        lblFecha.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblFecha.setForeground(new java.awt.Color(204, 204, 255));
        lblFecha.setText("Fecha de hoy");

        lblTituloPendientes.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblTituloPendientes.setForeground(new java.awt.Color(204, 204, 255));
        lblTituloPendientes.setText("Pendientes");

        lblNumCompletadas.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblNumCompletadas.setForeground(new java.awt.Color(204, 204, 255));
        lblNumCompletadas.setText("0");

        lblTituloCompletadas1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblTituloCompletadas1.setForeground(new java.awt.Color(204, 204, 255));
        lblTituloCompletadas1.setText("Completadas");

        lblNumPendientes.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblNumPendientes.setForeground(new java.awt.Color(204, 204, 255));
        lblNumPendientes.setText("0");

        lblTituloProgreso.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblTituloProgreso.setForeground(new java.awt.Color(204, 204, 255));
        lblTituloProgreso.setText("Progreso académico");

        lblPorcentaje.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblPorcentaje.setForeground(new java.awt.Color(204, 204, 255));
        lblPorcentaje.setText("0%");

        lblProximas.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblProximas.setForeground(new java.awt.Color(204, 204, 255));
        lblProximas.setText("Próximas a vencer");

        tablasProximas.setBackground(new java.awt.Color(153, 153, 153));
        tablasProximas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Título", "Materia", "Entrega", "Prioridad"
            }
        ));
        tablasProximas.setEditingColumn(4);
        tablasProximas.setGridColor(new java.awt.Color(153, 153, 153));
        scrollProximas.setViewportView(tablasProximas);

        javax.swing.GroupLayout barraProgresoLayout = new javax.swing.GroupLayout(barraProgreso);
        barraProgreso.setLayout(barraProgresoLayout);
        barraProgresoLayout.setHorizontalGroup(
            barraProgresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(barraProgresoLayout.createSequentialGroup()
                .addGroup(barraProgresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(barraProgresoLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(panelInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(barraProgresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(barraProgresoLayout.createSequentialGroup()
                                .addGap(57, 57, 57)
                                .addGroup(barraProgresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(barraProgresoLayout.createSequentialGroup()
                                        .addGroup(barraProgresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(lblBienvenida1)
                                            .addComponent(lblFecha)
                                            .addComponent(lblProximas)
                                            .addComponent(scrollProximas))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnNuevaT))
                                    .addGroup(barraProgresoLayout.createSequentialGroup()
                                        .addComponent(lblTituloPendientes)
                                        .addGap(18, 18, 18)
                                        .addComponent(lblTituloCompletadas1)
                                        .addGap(18, 18, 18)
                                        .addGroup(barraProgresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jProgressBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblTituloProgreso)))))
                            .addGroup(barraProgresoLayout.createSequentialGroup()
                                .addGap(117, 117, 117)
                                .addComponent(lblNumPendientes)
                                .addGap(151, 151, 151)
                                .addComponent(lblNumCompletadas)
                                .addGap(181, 181, 181)
                                .addComponent(lblPorcentaje, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(1000, 1667, Short.MAX_VALUE))
        );
        barraProgresoLayout.setVerticalGroup(
            barraProgresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(barraProgresoLayout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(barraProgresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(barraProgresoLayout.createSequentialGroup()
                        .addGroup(barraProgresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblBienvenida1)
                            .addComponent(btnNuevaT, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblFecha)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(barraProgresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblTituloPendientes)
                            .addComponent(lblTituloCompletadas1)
                            .addComponent(lblTituloProgreso))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(barraProgresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNumPendientes)
                            .addComponent(lblNumCompletadas)
                            .addComponent(lblPorcentaje))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jProgressBar1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11)
                        .addComponent(lblProximas)))
                .addGap(18, 18, 18)
                .addComponent(scrollProximas, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(156, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(barraProgreso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(barraProgreso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNuevaTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevaTActionPerformed
        JTextField titulo = new JTextField();
        JTextField materia = new JTextField();
        JTextField descripcion = new JTextField();
        JTextField entrega = new JTextField(LocalDate.now().plusDays(1).format(FORMATO));
        JComboBox<String> prioridad = new JComboBox<>(new String[]{"Alta", "Media", "Baja"});
        prioridad.setSelectedItem("Media");
        Object[] campos = {"Título", titulo, "Materia", materia, "Descripción", descripcion,
            "Entrega (dd/MM/aaaa)", entrega, "Prioridad", prioridad};

        // Se repite con lo ya escrito hasta que los datos valgan o se cancele.
        while (JOptionPane.showConfirmDialog(this, campos, "Nueva tarea",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            if (titulo.getText().isBlank()) {
                JOptionPane.showMessageDialog(this, "Escribe un título.");
                continue;
            }
            try {
                LocalDate fecha = LocalDate.parse(entrega.getText().trim(), FORMATO);
                gestor.agregar(new Tarea(titulo.getText().trim(), descripcion.getText().trim(),
                        materia.getText().trim(), fecha, (String) prioridad.getSelectedItem()));
                actualizarDashboard();
                return;
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(this, "La fecha no existe o no tiene la forma dd/MM/aaaa.");
            }
        }
    }//GEN-LAST:event_btnNuevaTActionPerformed

    private void btnEstadisticasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadisticasActionPerformed
        Map<String, int[]> porMateria = new TreeMap<>();
        for (Tarea t : gestor.getTareas()) {
            String materia = t.getMateria().isEmpty() ? "Sin materia" : t.getMateria();
            int[] cuenta = porMateria.computeIfAbsent(materia, k -> new int[2]);
            cuenta[0] += t.isCompletada() ? 1 : 0;
            cuenta[1]++;
        }
        StringBuilder texto = new StringBuilder("Progreso total: " + gestor.progreso() + " %\n");
        porMateria.forEach((materia, c) ->
                texto.append('\n').append(materia).append(": ").append(c[0]).append(" de ").append(c[1]));
        JOptionPane.showMessageDialog(this, texto.toString(), "Estadísticas", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnEstadisticasActionPerformed

    private void btnCalendarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalendarioActionPerformed

    }//GEN-LAST:event_btnCalendarioActionPerformed

    private void btnMisTareasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMisTareasActionPerformed
        List<Tarea> tareas = gestor.ordenadasPorFecha();
        if (tareas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aún no hay tareas. Crea una con «+ Nueva Tarea».");
            return;
        }

        JList<String> lista = new JList<>(tareas.stream()
                .map(t -> (t.isCompletada() ? "✓ " : "○ ") + t.getFecha().format(FORMATO) + "  " + t.getTitulo()
                        + (t.getMateria().isEmpty() ? "" : " (" + t.getMateria() + ")"))
                .toArray(String[]::new));
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lista.setSelectedIndex(0);
        String[] acciones = {"Completar o reabrir", "Eliminar", "Cerrar"};
        int accion = JOptionPane.showOptionDialog(this, new JScrollPane(lista), "Mis tareas",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, acciones, acciones[2]);
        if (accion < 0 || accion > 1 || lista.isSelectionEmpty()) {
            return;
        }

        Tarea elegida = tareas.get(lista.getSelectedIndex());
        if (accion == 0) {
            elegida.setCompletada(!elegida.isCompletada());
        } else {
            gestor.eliminar(elegida);
        }
        actualizarDashboard();
    }//GEN-LAST:event_btnMisTareasActionPerformed

    private void btnInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInicioActionPerformed
        actualizarDashboard();
    }//GEN-LAST:event_btnInicioActionPerformed
    private void estilo(JLabel l, Color color) {
        l.setForeground(color);
        l.setFont(new Font("Segoe UI", l.getFont().getStyle(), l.getFont().getSize()));
    }

    private void aplicarEstilo() {
        getContentPane().setBackground(FONDO);
        barraProgreso.setBackground(FONDO);

        for (JLabel l : new JLabel[]{lblBienvenida1, lblTituloPendientes, lblTituloCompletadas1, lblTituloProgreso, lblProximas, lblNumPendientes, lblNumCompletadas, lblPorcentaje}) {
            estilo(l, TEXTO);
        }
        estilo(lblFecha, TEXTO_SEC);
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblLogo.setForeground(ACENTO);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitulo.setForeground(TEXTO_SEC);
        for (JButton b : new JButton[]{btnInicio, btnMisTareas, btnCalendario, btnEstadisticas}) {
            b.setForeground(TEXTO);
            b.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            b.setHorizontalAlignment(SwingConstants.LEFT);
            b.setBorderPainted(false);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
        btnCalendario.setEnabled(false);
        btnCalendario.setToolTipText("Todavía no está disponible");
        btnNuevaT.setContentAreaFilled(true);
        btnNuevaT.setOpaque(true);
        btnNuevaT.setBackground(ACENTO);
        btnNuevaT.setForeground(Color.WHITE);
        btnNuevaT.setBorderPainted(false);
        btnNuevaT.setFocusPainted(false);
        btnNuevaT.setCursor(new Cursor(Cursor.HAND_CURSOR));
        jProgressBar1.setMinimum(0);
        jProgressBar1.setMaximum(100);
        jProgressBar1.setValue(gestor.progreso());
        jProgressBar1.setBackground(BORDE);
        jProgressBar1.setForeground(ACENTO);
        jProgressBar1.setBorderPainted(false);
        jProgressBar1.setStringPainted(false);
        jProgressBar1.setPreferredSize(new java.awt.Dimension(300, 12));
        ((javax.swing.table.DefaultTableModel) tablasProximas.getModel()).setRowCount(0);
        tablasProximas.setBackground(PANEL);
        tablasProximas.setForeground(TEXTO);
        tablasProximas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablasProximas.setGridColor(BORDE);
        tablasProximas.setRowHeight(32);
        tablasProximas.setShowVerticalLines(false);
        tablasProximas.setSelectionBackground(ACENTO);
        tablasProximas.setSelectionForeground(Color.WHITE);
        javax.swing.table.JTableHeader h = tablasProximas.getTableHeader();
        h.setBackground(BORDE);
        h.setForeground(TEXTO);
        h.setFont(new Font("Segoe UI", Font.BOLD, 14));
        h.setReorderingAllowed(false);
        scrollProximas.setBorder(null);
        scrollProximas.getViewport().setBackground(PANEL);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new focusup().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel barraProgreso;
    private javax.swing.JButton btnCalendario;
    private javax.swing.JButton btnEstadisticas;
    private javax.swing.JButton btnInicio;
    private javax.swing.JButton btnMisTareas;
    private javax.swing.JButton btnNuevaT;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JProgressBar jProgressBar1;
    private javax.swing.JLabel lblBienvenida1;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNumCompletadas;
    private javax.swing.JLabel lblNumPendientes;
    private javax.swing.JLabel lblPorcentaje;
    private javax.swing.JLabel lblProximas;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTituloCompletadas1;
    private javax.swing.JLabel lblTituloPendientes;
    private javax.swing.JLabel lblTituloProgreso;
    private javax.swing.JPanel panelInicio;
    private javax.swing.JScrollPane scrollProximas;
    private javax.swing.JTable tablasProximas;
    // End of variables declaration//GEN-END:variables

    private void actualizarTablaProximas() {
        modeloProximas.setRowCount(0);
        List<Tarea> proximas = gestor.obtenerProximas();

        for (Tarea t : proximas) {
            modeloProximas.addRow(new Object[]{
                t.getTitulo(),
                t.getMateria(),
                t.getFecha().format(FORMATO),
                t.getPrioridad()
            });
        }
    }
}
