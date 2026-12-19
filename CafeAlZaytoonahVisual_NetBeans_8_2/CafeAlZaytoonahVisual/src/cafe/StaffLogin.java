package cafe;

public class StaffLogin extends javax.swing.JFrame {

    public StaffLogin() {
        initComponents();
        setupActions();
    }

    private void setupActions() {
        btnLogin.addActionListener(e -> {
            if (txtEmployeeId.getText().trim().isEmpty() || txtUsername.getText().trim().isEmpty()
                    || txtPassword.getPassword().length < 8) {
                lblMessage.setText("Please enter your ID, username and a password of at least 8 characters.");
            } else {
                lblMessage.setText("Login successful.");
                if (cmbRole.getSelectedIndex() == 0) new CashierPayment().setVisible(true);
                else new BaristaManager().setVisible(true);
            }
        });
        btnClear.addActionListener(e -> {
            txtEmployeeId.setText(""); txtUsername.setText(""); txtPassword.setText("");
            cmbRole.setSelectedIndex(0); cmbShift.setSelectedIndex(0); lblMessage.setText(" ");
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        pnlScreen = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        lblTxtEmployeeId = new javax.swing.JLabel();
        txtEmployeeId = new javax.swing.JTextField();
        lblTxtUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblTxtPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblCmbRole = new javax.swing.JLabel();
        cmbRole = new javax.swing.JComboBox<String>();
        lblCmbShift = new javax.swing.JLabel();
        cmbShift = new javax.swing.JComboBox<String>();
        btnLogin = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        lblMessage = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cafe Al-Zaytoonah - Staff Login Page");
        setResizable(false);
        pnlScreen.setBackground(new java.awt.Color(249, 250, 248));
        pnlScreen.setPreferredSize(new java.awt.Dimension(900, 550));
        pnlScreen.setLayout(null);

        lblHeader.setFont(new java.awt.Font("SansSerif", 1, 22));
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setBackground(new java.awt.Color(27, 91, 68));
        lblHeader.setText("Cafe Al-Zaytoonah  -  Staff Login Page");
        lblHeader.setOpaque(true);
        lblHeader.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlScreen.add(lblHeader);
        lblHeader.setBounds(0, 0, 900, 68);

        lblTxtEmployeeId.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtEmployeeId.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtEmployeeId.setText("Employee ID");
        pnlScreen.add(lblTxtEmployeeId);
        lblTxtEmployeeId.setBounds(180, 95, 540, 22);

        txtEmployeeId.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtEmployeeId.setText("EMP-101");
        pnlScreen.add(txtEmployeeId);
        txtEmployeeId.setBounds(180, 119, 540, 38);

        lblTxtUsername.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtUsername.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtUsername.setText("Username / Email");
        pnlScreen.add(lblTxtUsername);
        lblTxtUsername.setBounds(180, 169, 540, 22);

        txtUsername.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtUsername.setText("ahmad@alzaytoonah.edu.jo");
        pnlScreen.add(txtUsername);
        txtUsername.setBounds(180, 193, 540, 38);

        lblTxtPassword.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtPassword.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtPassword.setText("Password");
        pnlScreen.add(lblTxtPassword);
        lblTxtPassword.setBounds(180, 243, 540, 22);

        txtPassword.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtPassword.setText("demo1234");
        pnlScreen.add(txtPassword);
        txtPassword.setBounds(180, 267, 540, 38);

        lblCmbRole.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblCmbRole.setForeground(new java.awt.Color(35, 46, 42));
        lblCmbRole.setText("Role");
        pnlScreen.add(lblCmbRole);
        lblCmbRole.setBounds(180, 317, 258, 22);

        cmbRole.setFont(new java.awt.Font("SansSerif", 0, 15));
        cmbRole.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] {"Cashier", "Barista", "Manager"}));
        pnlScreen.add(cmbRole);
        cmbRole.setBounds(180, 341, 258, 38);

        lblCmbShift.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblCmbShift.setForeground(new java.awt.Color(35, 46, 42));
        lblCmbShift.setText("Shift");
        pnlScreen.add(lblCmbShift);
        lblCmbShift.setBounds(462, 317, 258, 22);

        cmbShift.setFont(new java.awt.Font("SansSerif", 0, 15));
        cmbShift.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] {"Morning", "Evening"}));
        pnlScreen.add(cmbShift);
        cmbShift.setBounds(462, 341, 258, 38);

        btnLogin.setFont(new java.awt.Font("SansSerif", 1, 14));
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setBackground(new java.awt.Color(27, 91, 68));
        btnLogin.setText("Login");
        pnlScreen.add(btnLogin);
        btnLogin.setBounds(228, 420, 200, 42);

        btnClear.setFont(new java.awt.Font("SansSerif", 1, 14));
        btnClear.setForeground(new java.awt.Color(27, 91, 68));
        btnClear.setBackground(new java.awt.Color(255, 255, 255));
        btnClear.setText("Clear");
        pnlScreen.add(btnClear);
        btnClear.setBounds(472, 420, 200, 42);

        lblMessage.setFont(new java.awt.Font("SansSerif", 0, 14));
        lblMessage.setForeground(new java.awt.Color(27, 91, 68));
        lblMessage.setText(" ");
        pnlScreen.add(lblMessage);
        lblMessage.setBounds(38, 510, 824, 26);

        getContentPane().add(pnlScreen, java.awt.BorderLayout.CENTER);
        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        CafeApp.setLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new StaffLogin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnlScreen;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblTxtEmployeeId;
    private javax.swing.JTextField txtEmployeeId;
    private javax.swing.JLabel lblTxtUsername;
    private javax.swing.JTextField txtUsername;
    private javax.swing.JLabel lblTxtPassword;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JLabel lblCmbRole;
    private javax.swing.JComboBox<String> cmbRole;
    private javax.swing.JLabel lblCmbShift;
    private javax.swing.JComboBox<String> cmbShift;
    private javax.swing.JButton btnLogin;
    private javax.swing.JButton btnClear;
    private javax.swing.JLabel lblMessage;
    // End of variables declaration//GEN-END:variables
}
