/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package smart.food.restaurant.system;

import Database.connection.system.UserDAO;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author Administrator
 */
public class Login extends javax.swing.JFrame {
    
    private void openDashboard(String role) {
        
   switch (role) {
    case "Admin" -> {
        System.out.println("Opening Admin Dashboard...");
        Admin admin = new Admin();
        admin.setVisible(true);
    }
    case "HeadChef" -> {
        System.out.println("Opening HeadChef Dashboard...");
        HeadChef headchef = new HeadChef();
        headchef.setVisible(true);
    }
    case "HallManager" -> {
        System.out.println("Opening HallManager Dashboard...");
        HallManager manager = new HallManager();
        manager.setVisible(true);
    }
    case "Waiter" -> {
        System.out.println("Opening Waiter Dashboard...");
        Waiter waiter = null;
       try {
           waiter = new Waiter();
       } catch (SQLException ex) {
           Logger.getLogger(Login.class.getName()).log(Level.SEVERE, null, ex);
       }
        waiter.setVisible(true);
    }


    case "Chef" -> {
        System.out.println("Opening Chef Dashboard...");
        Chef chef = new Chef();
        chef.setVisible(true);
    }
    default -> {
        JOptionPane.showMessageDialog(this, "Unknown role!", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

this.dispose(); // Close the login form after opening the dashboard
    }

    public Login() {
        initComponents();
    }
 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlRIGHT = new javax.swing.JPanel();
        pnlLEFT = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblLOGIN = new javax.swing.JLabel();
        lblUSERNAME = new javax.swing.JLabel();
        lblUSERTYPE = new javax.swing.JLabel();
        lblPASSWORD = new javax.swing.JLabel();
        txtUSERNAME = new javax.swing.JTextField();
        cmbUSERTYPE = new javax.swing.JComboBox<>();
        pwdPASSWORD = new javax.swing.JPasswordField();
        btnLOGIN = new javax.swing.JButton();
        btnCANCEL = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(800, 500));

        pnlRIGHT.setBackground(new java.awt.Color(255, 255, 255));
        pnlRIGHT.setForeground(new java.awt.Color(255, 255, 255));
        pnlRIGHT.setPreferredSize(new java.awt.Dimension(800, 500));

        pnlLEFT.setBackground(new java.awt.Color(0, 102, 102));
        pnlLEFT.setPreferredSize(new java.awt.Dimension(400, 250));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/smart/food/restaurant/system/smart.jpg"))); // NOI18N
        jLabel1.setText("SMART FOOD RESTAURANT MANAGEMENT SYSTEM");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel2.setText("SMARTFOOD RESTAURANT SYSTEM");

        javax.swing.GroupLayout pnlLEFTLayout = new javax.swing.GroupLayout(pnlLEFT);
        pnlLEFT.setLayout(pnlLEFTLayout);
        pnlLEFTLayout.setHorizontalGroup(
            pnlLEFTLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLEFTLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(55, Short.MAX_VALUE))
            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );
        pnlLEFTLayout.setVerticalGroup(
            pnlLEFTLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlLEFTLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        lblLOGIN.setBackground(new java.awt.Color(255, 255, 255));
        lblLOGIN.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblLOGIN.setForeground(new java.awt.Color(0, 0, 0));
        lblLOGIN.setText("LOGIN");
        lblLOGIN.setName("LOGIN"); // NOI18N

        lblUSERNAME.setForeground(new java.awt.Color(0, 0, 0));
        lblUSERNAME.setText("USERNAME");

        lblUSERTYPE.setForeground(new java.awt.Color(0, 0, 0));
        lblUSERTYPE.setText("USERTYPE");

        lblPASSWORD.setForeground(new java.awt.Color(0, 0, 0));
        lblPASSWORD.setText("PASSWORD");

        txtUSERNAME.setPreferredSize(new java.awt.Dimension(70, 25));

        cmbUSERTYPE.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Admin", "Waiter", "HeadChef", "HallManager", "Chef", " " }));
        cmbUSERTYPE.setPreferredSize(new java.awt.Dimension(70, 25));

        btnLOGIN.setText("LOGIN");
        btnLOGIN.setPreferredSize(new java.awt.Dimension(75, 30));
        btnLOGIN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLOGINActionPerformed(evt);
            }
        });

        btnCANCEL.setText("CANCEL");
        btnCANCEL.setPreferredSize(new java.awt.Dimension(75, 30));
        btnCANCEL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCANCELActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlRIGHTLayout = new javax.swing.GroupLayout(pnlRIGHT);
        pnlRIGHT.setLayout(pnlRIGHTLayout);
        pnlRIGHTLayout.setHorizontalGroup(
            pnlRIGHTLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRIGHTLayout.createSequentialGroup()
                .addComponent(pnlLEFT, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlRIGHTLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblLOGIN, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlRIGHTLayout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(btnLOGIN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(74, 74, 74)
                        .addComponent(btnCANCEL, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlRIGHTLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(lblUSERNAME, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblPASSWORD, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblUSERTYPE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pwdPASSWORD)
                        .addComponent(cmbUSERTYPE, 0, 158, Short.MAX_VALUE)
                        .addComponent(txtUSERNAME, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(98, Short.MAX_VALUE))
        );
        pnlRIGHTLayout.setVerticalGroup(
            pnlRIGHTLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRIGHTLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblLOGIN, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(lblUSERNAME)
                .addGap(35, 35, 35)
                .addComponent(txtUSERNAME, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(lblUSERTYPE)
                .addGap(18, 18, 18)
                .addComponent(cmbUSERTYPE, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(lblPASSWORD)
                .addGap(39, 39, 39)
                .addComponent(pwdPASSWORD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(58, 58, 58)
                .addGroup(pnlRIGHTLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLOGIN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCANCEL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(pnlLEFT, javax.swing.GroupLayout.DEFAULT_SIZE, 552, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlRIGHT, javax.swing.GroupLayout.DEFAULT_SIZE, 762, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlRIGHT, javax.swing.GroupLayout.DEFAULT_SIZE, 552, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCANCELActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCANCELActionPerformed
          System.exit(0);  // Completely close the application
    }//GEN-LAST:event_btnCANCELActionPerformed

    private void btnLOGINActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLOGINActionPerformed
          String username = txtUSERNAME.getText();
          String password = new String(pwdPASSWORD.getPassword());
          String role = cmbUSERTYPE.getSelectedItem().toString();

    UserDAO userDAO = new UserDAO();
    if (userDAO.authenticateUser(username, password, role)) {
        JOptionPane.showMessageDialog(this, "Login successful!");
        openDashboard(role);  // Function to open the respective dashboard
    } else {
        JOptionPane.showMessageDialog(this, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnLOGINActionPerformed

   
    public static void main(String args[]) {
              java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCANCEL;
    private javax.swing.JButton btnLOGIN;
    private javax.swing.JComboBox<String> cmbUSERTYPE;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lblLOGIN;
    private javax.swing.JLabel lblPASSWORD;
    private javax.swing.JLabel lblUSERNAME;
    private javax.swing.JLabel lblUSERTYPE;
    private javax.swing.JPanel pnlLEFT;
    private javax.swing.JPanel pnlRIGHT;
    private javax.swing.JPasswordField pwdPASSWORD;
    private javax.swing.JTextField txtUSERNAME;
    // End of variables declaration//GEN-END:variables
}






