package cafe;

public class BaristaManager extends javax.swing.JFrame {

    public BaristaManager() {
        initComponents();
        setupActions();
    }

    private void setupActions() {
        cmbStatus.setSelectedItem(CafeData.status);
        btnUpdate.addActionListener(e -> {
            CafeData.status = cmbStatus.getSelectedItem().toString();
            lblMessage.setText("ORD-105 status: " + CafeData.status);
        });
        btnSave.addActionListener(e -> {
            try {
                String name = txtName.getText().trim();
                double price = Double.parseDouble(txtPrice.getText().trim());
                if (name.isEmpty() || txtDescription.getText().trim().isEmpty()
                        || !Double.isFinite(price) || price <= 0) throw new NumberFormatException();
                CafeData.Item item = CafeData.findName(name);
                if (item == null) CafeData.menu.add(new CafeData.Item(name, cmbCategory.getSelectedItem().toString(), price));
                else { item.price = price; item.category = cmbCategory.getSelectedItem().toString(); }
                lblMessage.setText("Menu item saved.");
            } catch (NumberFormatException ex) { lblMessage.setText("Enter a name, description and positive price."); }
        });
        btnDelete.addActionListener(e -> {
            CafeData.Item item = CafeData.findName(txtName.getText().trim());
            if (item != null) { CafeData.menu.remove(item); lblMessage.setText("Menu item deleted."); }
            else lblMessage.setText("Item not found.");
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        pnlScreen = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        lblBarista = new javax.swing.JLabel();
        lblCmbOrder = new javax.swing.JLabel();
        cmbOrder = new javax.swing.JComboBox<String>();
        lblCmbStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<String>();
        btnUpdate = new javax.swing.JButton();
        separator = new javax.swing.JSeparator();
        lblManager = new javax.swing.JLabel();
        lblTxtName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblCmbCategory = new javax.swing.JLabel();
        cmbCategory = new javax.swing.JComboBox<String>();
        lblTxtPrice = new javax.swing.JLabel();
        txtPrice = new javax.swing.JTextField();
        lblTxtDescription = new javax.swing.JLabel();
        txtDescription = new javax.swing.JTextField();
        btnSave = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        lblMessage = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cafe Al-Zaytoonah - Barista & Manager Screen");
        setResizable(false);
        pnlScreen.setBackground(new java.awt.Color(249, 250, 248));
        pnlScreen.setPreferredSize(new java.awt.Dimension(900, 550));
        pnlScreen.setLayout(null);

        lblHeader.setFont(new java.awt.Font("SansSerif", 1, 22));
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setBackground(new java.awt.Color(27, 91, 68));
        lblHeader.setText("Cafe Al-Zaytoonah  -  Barista & Manager Screen");
        lblHeader.setOpaque(true);
        lblHeader.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlScreen.add(lblHeader);
        lblHeader.setBounds(0, 0, 900, 68);

        lblBarista.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblBarista.setForeground(new java.awt.Color(35, 46, 42));
        lblBarista.setText("Part A: Barista Order Status");
        pnlScreen.add(lblBarista);
        lblBarista.setBounds(38, 87, 824, 22);

        lblCmbOrder.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblCmbOrder.setForeground(new java.awt.Color(35, 46, 42));
        lblCmbOrder.setText("Order Number");
        pnlScreen.add(lblCmbOrder);
        lblCmbOrder.setBounds(38, 121, 270, 22);

        cmbOrder.setFont(new java.awt.Font("SansSerif", 0, 15));
        cmbOrder.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] {"ORD-105"}));
        pnlScreen.add(cmbOrder);
        cmbOrder.setBounds(38, 145, 270, 38);

        lblCmbStatus.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblCmbStatus.setForeground(new java.awt.Color(35, 46, 42));
        lblCmbStatus.setText("Order Status");
        pnlScreen.add(lblCmbStatus);
        lblCmbStatus.setBounds(328, 121, 270, 22);

        cmbStatus.setFont(new java.awt.Font("SansSerif", 0, 15));
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] {"Preparing", "Ready"}));
        pnlScreen.add(cmbStatus);
        cmbStatus.setBounds(328, 145, 270, 38);

        btnUpdate.setFont(new java.awt.Font("SansSerif", 1, 14));
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setBackground(new java.awt.Color(27, 91, 68));
        btnUpdate.setText("Update Status");
        pnlScreen.add(btnUpdate);
        btnUpdate.setBounds(618, 145, 244, 42);

        pnlScreen.add(separator);
        separator.setBounds(38, 218, 824, 2);

        lblManager.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblManager.setForeground(new java.awt.Color(35, 46, 42));
        lblManager.setText("Part B: Manager Menu Control");
        pnlScreen.add(lblManager);
        lblManager.setBounds(38, 243, 824, 22);

        lblTxtName.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtName.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtName.setText("Item Name");
        pnlScreen.add(lblTxtName);
        lblTxtName.setBounds(38, 277, 400, 22);

        txtName.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtName.setText("Spanish Latte");
        pnlScreen.add(txtName);
        txtName.setBounds(38, 301, 400, 38);

        lblCmbCategory.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblCmbCategory.setForeground(new java.awt.Color(35, 46, 42));
        lblCmbCategory.setText("Category");
        pnlScreen.add(lblCmbCategory);
        lblCmbCategory.setBounds(462, 277, 400, 22);

        cmbCategory.setFont(new java.awt.Font("SansSerif", 0, 15));
        cmbCategory.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] {"Hot Drinks", "Cold Drinks", "Food"}));
        cmbCategory.setSelectedIndex(1);
        pnlScreen.add(cmbCategory);
        cmbCategory.setBounds(462, 301, 400, 38);

        lblTxtPrice.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtPrice.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtPrice.setText("Price (JOD)");
        pnlScreen.add(lblTxtPrice);
        lblTxtPrice.setBounds(38, 353, 270, 22);

        txtPrice.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtPrice.setText("3.25");
        pnlScreen.add(txtPrice);
        txtPrice.setBounds(38, 377, 270, 38);

        lblTxtDescription.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtDescription.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtDescription.setText("Description");
        pnlScreen.add(lblTxtDescription);
        lblTxtDescription.setBounds(328, 353, 534, 22);

        txtDescription.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtDescription.setText("Espresso with cold milk and condensed milk");
        pnlScreen.add(txtDescription);
        txtDescription.setBounds(328, 377, 534, 38);

        btnSave.setFont(new java.awt.Font("SansSerif", 1, 14));
        btnSave.setForeground(new java.awt.Color(255, 255, 255));
        btnSave.setBackground(new java.awt.Color(27, 91, 68));
        btnSave.setText("Add / Save Item");
        pnlScreen.add(btnSave);
        btnSave.setBounds(214, 447, 224, 42);

        btnDelete.setFont(new java.awt.Font("SansSerif", 1, 14));
        btnDelete.setForeground(new java.awt.Color(27, 91, 68));
        btnDelete.setBackground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Delete Item");
        pnlScreen.add(btnDelete);
        btnDelete.setBounds(462, 447, 224, 42);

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
        java.awt.EventQueue.invokeLater(() -> new BaristaManager().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnlScreen;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblBarista;
    private javax.swing.JLabel lblCmbOrder;
    private javax.swing.JComboBox<String> cmbOrder;
    private javax.swing.JLabel lblCmbStatus;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JSeparator separator;
    private javax.swing.JLabel lblManager;
    private javax.swing.JLabel lblTxtName;
    private javax.swing.JTextField txtName;
    private javax.swing.JLabel lblCmbCategory;
    private javax.swing.JComboBox<String> cmbCategory;
    private javax.swing.JLabel lblTxtPrice;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JLabel lblTxtDescription;
    private javax.swing.JTextField txtDescription;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnDelete;
    private javax.swing.JLabel lblMessage;
    // End of variables declaration//GEN-END:variables
}
