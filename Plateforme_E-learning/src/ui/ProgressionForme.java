/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ui;
import dao.ApprenantDAO;
import dao.CoursDAO;
import dao.ProgressionDAO;

import model.Apprenant;
import model.Cours;
import model.Progression;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.Date;
import java.util.List;

/**
 *
 * @author client1
 */
public class ProgressionForme extends javax.swing.JInternalFrame {
    public void filterByMinScoreFromMenu(int minScore) {
    try {
        // ton DAO a déjà findByMinScore(minScore) d'après ton GlobalTest
        java.util.List<model.Progression> list = progressionDAO.findByMinScore(minScore);
        fillTable(list); // ta méthode fillTable(List<Progression>)
        clearForm();
    } catch (Exception ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Erreur filtre: " + ex.getMessage());
    }
}
    private final ProgressionDAO progressionDAO = new ProgressionDAO();
private final CoursDAO coursDAO = new CoursDAO();
private final ApprenantDAO apprenantDAO = new ApprenantDAO();

private DefaultTableModel model;
private int selectedId = -1;
private void loadCombos() {
    try {
        cbCours.removeAllItems();
        cbApprenant.removeAllItems();

        for (Cours c : coursDAO.findAll()) cbCours.addItem(c);
        for (Apprenant a : apprenantDAO.findAll()) cbApprenant.addItem(a);
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erreur combos: " + ex.getMessage());
    }
}

private void loadAll() {
    try {
        fillTable(progressionDAO.findAll());
        clearForm();
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erreur load: " + ex.getMessage());
    }
}

private void fillTable(List<Progression> list) {
    model.setRowCount(0);
    try {
        for (Progression p : list) {
            Cours c = coursDAO.findById(p.getCoursId());
            Apprenant a = apprenantDAO.findById(p.getApprenantId());
            model.addRow(new Object[]{p.getId(), c, a, p.getDateProgression(), p.getScore()});
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erreur table: " + ex.getMessage());
    }
}

private Progression readFormForInsert() {
    Object cObj = cbCours.getSelectedItem();
    Object aObj = cbApprenant.getSelectedItem();
    java.util.Date utilDate = dcDateProgression.getDate();
    int score = (Integer) spScore.getValue();

    if (cObj == null || aObj == null) throw new IllegalArgumentException("Cours et apprenant obligatoires.");
    if (utilDate == null) throw new IllegalArgumentException("Date obligatoire.");
    if (score < 0 || score > 100) throw new IllegalArgumentException("Score 0..100");

    Cours c = (Cours) cObj;
    Apprenant a = (Apprenant) aObj;

    Date sqlDate = new Date(utilDate.getTime());
    return new Progression(0, c.getId(), a.getId(), sqlDate, score);
}

private Progression readFormForUpdate() {
    if (selectedId == -1) throw new IllegalArgumentException("Sélection obligatoire.");
    Progression p = readFormForInsert();
    p.setId(selectedId);
    return p;
}

private void clearForm() {
    selectedId = -1;
    if (cbCours.getItemCount() > 0) cbCours.setSelectedIndex(0);
    if (cbApprenant.getItemCount() > 0) cbApprenant.setSelectedIndex(0);
    dcDateProgression.setDate(null);
    spScore.setValue(0);
    tblProgression.clearSelection();
}

    /**
     * Creates new form ProgressionForme
     */
    public ProgressionForme() {
        initComponents();
        // 1) Panel haut = form + boutons
    javax.swing.JPanel top = new javax.swing.JPanel(new java.awt.BorderLayout(15, 0));
    top.add(jPanel1, java.awt.BorderLayout.WEST);
    top.add(jPanel2, java.awt.BorderLayout.CENTER);
    
    jPanel2.setLayout(new javax.swing.BoxLayout(jPanel2, javax.swing.BoxLayout.Y_AXIS));

java.awt.Dimension btnSize = new java.awt.Dimension(140, 40);
btnAdd.setMaximumSize(btnSize);
btnUpdate.setMaximumSize(btnSize);
btnDelete.setMaximumSize(btnSize);

btnAdd.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
btnUpdate.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
btnDelete.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

jPanel2.removeAll();
jPanel2.add(btnAdd);
jPanel2.add(javax.swing.Box.createVerticalStrut(12));
jPanel2.add(btnUpdate);
jPanel2.add(javax.swing.Box.createVerticalStrut(12));
jPanel2.add(btnDelete);
jPanel2.add(javax.swing.Box.createVerticalGlue());

    // 2) Split vertical : haut (form), bas (tableau)
    javax.swing.JSplitPane split = new javax.swing.JSplitPane(
            javax.swing.JSplitPane.VERTICAL_SPLIT,
            top,
            jScrollPane1
    );
    split.setResizeWeight(0.35);     // 35% pour le haut
    split.setDividerSize(8);
    split.setBorder(null);

    // 3) Remplacer le contenu principal par le split
    getContentPane().removeAll();
    getContentPane().setLayout(new java.awt.BorderLayout());
    getContentPane().add(split, java.awt.BorderLayout.CENTER);

    revalidate();
    repaint();
        UITheme.applyInternalFrame(this);

// si tu as jPanel1/jPanel2/jPanel3
// UITheme.styleCard(jPanel1);
// UITheme.styleCard(jPanel2);
// UITheme.styleCard(jPanel3);

UITheme.stylePrimaryButton(btnAdd);
UITheme.stylePrimaryButton(btnUpdate);
UITheme.styleDangerButton(btnDelete);

UITheme.styleTable(tblProgression);
        setResizable(true);
setMaximizable(true);
setIconifiable(true);
setClosable(true);
        model = (DefaultTableModel) tblProgression.getModel();

// cacher ID
tblProgression.getColumnModel().getColumn(0).setMinWidth(0);
tblProgression.getColumnModel().getColumn(0).setMaxWidth(0);
tblProgression.getColumnModel().getColumn(0).setWidth(0);

// score
spScore.setValue(0);

loadCombos();
loadAll();

tblProgression.getSelectionModel().addListSelectionListener(e -> {
    if (e.getValueIsAdjusting()) return;
    int row = tblProgression.getSelectedRow();
    if (row >= 0) {
        selectedId = Integer.parseInt(model.getValueAt(row, 0).toString());

        Object cObj = model.getValueAt(row, 1);
        Object aObj = model.getValueAt(row, 2);
        if (cObj instanceof Cours) cbCours.setSelectedItem(cObj);
        if (aObj instanceof Apprenant) cbApprenant.setSelectedItem(aObj);

        Object d = model.getValueAt(row, 3);
        if (d instanceof java.sql.Date) {
            dcDateProgression.setDate(new java.util.Date(((java.sql.Date) d).getTime()));
        } else dcDateProgression.setDate(null);

        spScore.setValue((int) Math.round(Double.parseDouble(model.getValueAt(row, 4).toString())));
    }
});
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        cbCours = new javax.swing.JComboBox();
        cbApprenant = new javax.swing.JComboBox();
        dcDateProgression = new com.toedter.calendar.JDateChooser();
        spScore = new javax.swing.JSpinner();
        jPanel2 = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProgression = new javax.swing.JTable();

        jLabel1.setText("Cour");

        jLabel2.setText("Apprenant");

        jLabel3.setText("Date Progression");

        jLabel4.setText("Score");

        cbCours.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cbApprenant.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbApprenant.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbApprenantActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(28, 28, 28)))
                        .addGap(56, 56, 56)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cbCours, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbApprenant, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(spScore, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dcDateProgression, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(24, 24, 24)
                        .addComponent(jLabel2)
                        .addGap(22, 22, 22)
                        .addComponent(jLabel3))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(cbCours, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbApprenant, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(dcDateProgression, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(38, 38, 38)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(spScore, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 78, Short.MAX_VALUE))
        );

        btnAdd.setText("Ajouter");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        btnUpdate.setText("Modifier");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        btnDelete.setText("Supprimer");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(btnAdd)
                .addGap(29, 29, 29)
                .addComponent(btnUpdate)
                .addGap(18, 18, 18)
                .addComponent(btnDelete)
                .addContainerGap(102, Short.MAX_VALUE))
        );

        tblProgression.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Cours", "Apprenant", "Date", "Score"
            }
        ));
        jScrollPane1.setViewportView(tblProgression);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 521, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cbApprenantActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbApprenantActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbApprenantActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        // TODO add your handling code here:
        try {
    int id = progressionDAO.create(readFormForInsert());
    JOptionPane.showMessageDialog(this, "Ajouté id=" + id);
    loadAll();
} catch (Exception ex) {
    JOptionPane.showMessageDialog(this, "Erreur: " + ex.getMessage());
}
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed

        // TODO add your handling code here:
        try {
    if (selectedId == -1) { JOptionPane.showMessageDialog(this, "Sélectionne une ligne."); return; }
    boolean ok = progressionDAO.update(readFormForUpdate());
    JOptionPane.showMessageDialog(this, ok ? "Modifié." : "Aucune modification.");
    loadAll();
} catch (Exception ex) {
    JOptionPane.showMessageDialog(this, "Erreur: " + ex.getMessage());
}
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // TODO add your handling code here:
        try {
    if (selectedId == -1) { JOptionPane.showMessageDialog(this, "Sélectionne une ligne."); return; }
    int confirm = JOptionPane.showConfirmDialog(this, "Supprimer ?", "Confirm", JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        progressionDAO.delete(selectedId);
        JOptionPane.showMessageDialog(this, "Supprimé.");
        loadAll();
    }
} catch (Exception ex) {
    JOptionPane.showMessageDialog(this, "Erreur: " + ex.getMessage());
}
    }//GEN-LAST:event_btnDeleteActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox cbApprenant;
    private javax.swing.JComboBox cbCours;
    private com.toedter.calendar.JDateChooser dcDateProgression;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner spScore;
    private javax.swing.JTable tblProgression;
    // End of variables declaration//GEN-END:variables
}
