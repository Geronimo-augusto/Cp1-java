
package VIEW;


public class Alvenaria_GUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Alvenaria_GUI.class.getName());

    
    public Alvenaria_GUI() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        Tipo_Cbox = new javax.swing.JComboBox<>();
        SAIR_BTN = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jToolBar1 = new javax.swing.JToolBar();
        CALC_BTN = new javax.swing.JButton();
        CLEAN_BTN = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel16 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        BACK_BTN = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(51, 0, 51));
        jPanel1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel1.setPreferredSize(new java.awt.Dimension(1920, 1080));
        jPanel1.setLayout(null);

        jLabel2.setForeground(new java.awt.Color(255, 153, 0));
        jLabel2.setText("Fator de perda (%)");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(10, 120, 140, 16);

        jLabel3.setForeground(new java.awt.Color(255, 153, 0));
        jLabel3.setText("Largura da parede (m)");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(10, 190, 117, 16);

        jLabel4.setForeground(new java.awt.Color(255, 153, 0));
        jLabel4.setText("Altura da parede (m)");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(10, 260, 120, 16);

        jLabel6.setForeground(new java.awt.Color(255, 153, 0));
        jLabel6.setText("Tipo");
        jPanel1.add(jLabel6);
        jLabel6.setBounds(210, 120, 24, 16);

        Tipo_Cbox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "bloco", "tijolo" }));
        jPanel1.add(Tipo_Cbox);
        Tipo_Cbox.setBounds(210, 140, 180, 22);

        SAIR_BTN.setBackground(new java.awt.Color(51, 0, 51));
        SAIR_BTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fechar.png"))); // NOI18N
        SAIR_BTN.setBorder(null);
        jPanel1.add(SAIR_BTN);
        SAIR_BTN.setBounds(760, 10, 30, 30);

        jPanel2.setBackground(new java.awt.Color(255, 153, 51));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0)));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(null);

        jLabel7.setText("........");
        jPanel2.add(jLabel7);
        jLabel7.setBounds(30, 150, 24, 16);

        jLabel8.setText("VOCÊ VAI PRECISAR DE:");
        jPanel2.add(jLabel8);
        jLabel8.setBounds(30, 10, 140, 16);

        jLabel9.setText("M³ DE BRITA");
        jPanel2.add(jLabel9);
        jLabel9.setBounds(70, 150, 90, 16);

        jLabel10.setText(".......");
        jPanel2.add(jLabel10);
        jLabel10.setBounds(30, 90, 37, 16);

        jLabel11.setText("......");
        jPanel2.add(jLabel11);
        jLabel11.setBounds(30, 60, 18, 16);

        jLabel12.setText("BLOCOS");
        jPanel2.add(jLabel12);
        jLabel12.setBounds(70, 60, 50, 16);

        jLabel13.setText("SACOS DE CIMENTO");
        jPanel2.add(jLabel13);
        jLabel13.setBounds(70, 90, 130, 16);

        jLabel14.setText("........");
        jPanel2.add(jLabel14);
        jLabel14.setBounds(30, 120, 24, 16);

        jLabel15.setText("M³ DE AREIA");
        jPanel2.add(jLabel15);
        jLabel15.setBounds(70, 120, 90, 16);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(410, 140, 380, 230);

        jToolBar1.setBackground(new java.awt.Color(51, 0, 51));
        jToolBar1.setRollover(true);

        CALC_BTN.setText("CALCULAR");
        CALC_BTN.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        CALC_BTN.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        CALC_BTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CALC_BTNActionPerformed(evt);
            }
        });
        jToolBar1.add(CALC_BTN);

        CLEAN_BTN.setText("LIMPAR");
        CLEAN_BTN.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        CLEAN_BTN.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        CLEAN_BTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CLEAN_BTNActionPerformed(evt);
            }
        });
        jToolBar1.add(CLEAN_BTN);

        jPanel1.add(jToolBar1);
        jToolBar1.setBounds(420, 380, 270, 30);
        jPanel1.add(jTextField1);
        jTextField1.setBounds(10, 280, 100, 22);
        jPanel1.add(jTextField2);
        jTextField2.setBounds(10, 140, 100, 22);
        jPanel1.add(jTextField3);
        jTextField3.setBounds(10, 210, 100, 22);

        jSeparator1.setBackground(new java.awt.Color(255, 102, 0));
        jSeparator1.setForeground(new java.awt.Color(255, 102, 0));
        jPanel1.add(jSeparator1);
        jSeparator1.setBounds(0, 60, 800, 10);

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/calcular.png"))); // NOI18N
        jPanel1.add(jLabel16);
        jLabel16.setBounds(-10, 20, 630, 270);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Alvenaria.png"))); // NOI18N
        jPanel1.add(jLabel1);
        jLabel1.setBounds(0, 20, 630, 320);

        BACK_BTN.setBackground(new java.awt.Color(51, 0, 51));
        BACK_BTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/voltar.png"))); // NOI18N
        BACK_BTN.setBorder(null);
        BACK_BTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BACK_BTNActionPerformed(evt);
            }
        });
        jPanel1.add(BACK_BTN);
        BACK_BTN.setBounds(10, 10, 30, 23);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 798, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        setBounds(0, 0, 814, 508);
    }// </editor-fold>//GEN-END:initComponents

    private void CALC_BTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CALC_BTNActionPerformed
    }//GEN-LAST:event_CALC_BTNActionPerformed

    private void CLEAN_BTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CLEAN_BTNActionPerformed
    }//GEN-LAST:event_CLEAN_BTNActionPerformed

    private void BACK_BTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BACK_BTNActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BACK_BTNActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new Alvenaria_GUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BACK_BTN;
    private javax.swing.JButton CALC_BTN;
    private javax.swing.JButton CLEAN_BTN;
    private javax.swing.JButton SAIR_BTN;
    private javax.swing.JComboBox<String> Tipo_Cbox;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JToolBar jToolBar1;
    // End of variables declaration//GEN-END:variables
}
