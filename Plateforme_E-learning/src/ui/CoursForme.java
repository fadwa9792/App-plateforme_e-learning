/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ui;
import dao.CoursDAO;
import model.Cours;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 *
 * @author client1
 */
public class CoursForme extends javax.swing.JInternalFrame {
    public void filterByCategorieFromMenu(String categorie) {
    try {
        if (categorie == null || categorie.trim().isEmpty()) {
            loadAll();
            return;
        }
        fillTable(coursDAO.findByCategorie(categorie.trim()));
    } catch (Exception ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Erreur filtre: " + ex.getMessage());
    }
}
    private void loadAll() {
    try {
        fillTable(coursDAO.findAll());
        clearForm();
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erreur load: " + ex.getMessage());
    }
}

private void fillTable(List<Cours> list) {
    model.setRowCount(0);
    for (Cours c : list) {
        model.addRow(new Object[]{c.getId(), c.getTitre(), c.getCategorie(), c.getDureeHeures()});
    }
}

private Cours readFormForInsert() {
    String titre = txtTitre.getText().trim();
    String cat = txtCategorie.getText().trim();
    int duree = (Integer) spDuree.getValue();

    if (titre.isEmpty() || cat.isEmpty()) throw new IllegalArgumentException("Champs obligatoires.");
    if (duree <= 0) throw new IllegalArgumentException("Durée doit être > 0.");

    return new Cours(0, titre, cat, duree);
}

private Cours readFormForUpdate() {
    if (selectedId == -1) throw new IllegalArgumentException("Sélection obligatoire.");
    Cours c = readFormForInsert();
    c.setId(selectedId);
    return c;
}

private void clearForm() {
    selectedId = -1;
    txtTitre.setText("");
    txtCategorie.setText("");
    spDuree.setValue(1);
    tblCours.clearSelection();
}
    private final CoursDAO coursDAO = new CoursDAO();
private DefaultTableModel model;
private int selectedId = -1;

    /**
     * Creates new form CoursForme
     */
    public CoursForme() {
        initComponents();

    // Panel haut = formulaire + boutons
    javax.swing.JPanel top = new javax.swing.JPanel(new java.awt.BorderLayout(5, 0));
    top.add(jPanel1, java.awt.BorderLayout.WEST);

    // Boutons: choisis où tu les veux
    top.add(jPanel2, java.awt.BorderLayout.CENTER);   // à droite
    // top.add(jPanel2, java.awt.BorderLayout.WEST); // <-- si tu les veux à gauche

    // Boutons en colonne + taille normale (comme on a fait)
    jPanel2.setLayout(new javax.swing.BoxLayout(jPanel2, javax.swing.BoxLayout.Y_AXIS));
    java.awt.Dimension btnSize = new java.awt.Dimension(140, 40);
    btnAdd.setMaximumSize(btnSize);
    btnUpdate.setMaximumSize(btnSize);
    btnDelete.setMaximumSize(btnSize);

    btnAdd.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
    btnUpdate.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
    btnDelete.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
    // Pas de glue
// jPanel2.add(javax.swing.Box.createVerticalGlue());

// largeur fixe du bloc boutons
int w = 160;
jPanel2.setPreferredSize(new java.awt.Dimension(w, jPanel2.getPreferredSize().height));
jPanel2.setMinimumSize(new java.awt.Dimension(w, 0));
jPanel2.setMaximumSize(new java.awt.Dimension(w, Integer.MAX_VALUE));

    jPanel2.removeAll();
    jPanel2.add(btnAdd);
    jPanel2.add(javax.swing.Box.createVerticalStrut(12));
    jPanel2.add(btnUpdate);
    jPanel2.add(javax.swing.Box.createVerticalStrut(12));
    jPanel2.add(btnDelete);
    jPanel2.add(javax.swing.Box.createVerticalGlue());
    

    // Split vertical: haut (form), bas (table)
    javax.swing.JSplitPane split = new javax.swing.JSplitPane(
            javax.swing.JSplitPane.VERTICAL_SPLIT,
            top,
            jScrollPane1
    );
    split.setResizeWeight(0.30);
    split.setDividerSize(8);
    split.setBorder(null);

    // Remplacer le contenu
    getContentPane().removeAll();
    getContentPane().setLayout(new java.awt.BorderLayout());
    getContentPane().add(split, java.awt.BorderLayout.CENTER);

    revalidate();
    repaint();

    // Ton theme si tu l'utilises
    UITheme.applyInternalFrame(this);
    UITheme.stylePrimaryButton(btnAdd);
    UITheme.stylePrimaryButton(btnUpdate);
    UITheme.styleDangerButton(btnDelete);
    UITheme.styleTable(tblCours); 
        
        UITheme.applyInternalFrame(this);

UITheme.styleCard(jPanel1);
UITheme.styleCard(jPanel2);
UITheme.styleCard(jPanel3);

UITheme.styleLabel(jLabel1);
UITheme.styleLabel(jLabel2);
UITheme.styleLabel(jLabel3);

UITheme.styleField(txtTitre);
UITheme.styleField(txtCategorie);

UITheme.stylePrimaryButton(btnAdd);
UITheme.stylePrimaryButton(btnUpdate);
UITheme.styleDangerButton(btnDelete);

UITheme.styleTable(tblCours);
        this.setTitle("Onglet cours");
        
        
        model = (DefaultTableModel) tblCours.getModel();

// cacher colonne ID
tblCours.getColumnModel().getColumn(0).setMinWidth(0);
tblCours.getColumnModel().getColumn(0).setMaxWidth(0);
tblCours.getColumnModel().getColumn(0).setWidth(0);

// spinner min
spDuree.setValue(1);

loadAll();

tblCours.getSelectionModel().addListSelectionListener(e -> {
    if (e.getValueIsAdjusting()) return;
    int row = tblCours.getSelectedRow();
    if (row >= 0) {
        selectedId = Integer.parseInt(model.getValueAt(row, 0).toString());
        txtTitre.setText(model.getValueAt(row, 1).toString());
        txtCategorie.setText(model.getValueAt(row, 2).toString());
        spDuree.setValue(Integer.parseInt(model.getValueAt(row, 3).toString()));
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

        jPanel2 = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtTitre = new javax.swing.JTextField();
        txtCategorie = new javax.swing.JTextField();
        spDuree = new javax.swing.JSpinner();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCours = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Cours");
        setFont(new java.awt.Font("Gigi", 3, 24)); // NOI18N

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

        jLabel1.setText("Titre");

        jLabel2.setText("Categorie");

        jLabel3.setText("Duree en heures");

        txtTitre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTitreActionPerformed(evt);
            }
        });

        txtCategorie.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCategorieActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(spDuree, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCategorie, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTitre, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtTitre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtCategorie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(47, 47, 47)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(spDuree, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(44, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(166, 166, 166)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnDelete)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(101, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(btnAdd)
                .addGap(18, 18, 18)
                .addComponent(btnUpdate)
                .addGap(29, 29, 29)
                .addComponent(btnDelete)
                .addContainerGap(58, Short.MAX_VALUE))
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        tblCours.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Titre", "Catégorie", "Durée"
            }
        ));
        jScrollPane1.setViewportView(tblCours);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCategorieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCategorieActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCategorieActionPerformed

    private void txtTitreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTitreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTitreActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        // TODO add your handling code here:
        try {
    int id = coursDAO.create(readFormForInsert());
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
    boolean ok = coursDAO.update(readFormForUpdate());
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
        coursDAO.delete(selectedId);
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
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner spDuree;
    private javax.swing.JTable tblCours;
    private javax.swing.JTextField txtCategorie;
    private javax.swing.JTextField txtTitre;
    // End of variables declaration//GEN-END:variables
}
