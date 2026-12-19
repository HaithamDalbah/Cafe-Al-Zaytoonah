package cafe;

public class CustomerMenu extends javax.swing.JFrame {

    public CustomerMenu() {
        initComponents();
        setupActions();
    }

    private void setupActions() {
        lstMenu.setSelectedIndex(0);
        cmbCategory.addActionListener(e -> filterMenu());
        txtSearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filterMenu(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filterMenu(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filterMenu(); }
        });
        btnSend.addActionListener(e -> {
            try {
                int amount = Integer.parseInt(txtQuantity.getText().trim());
                if (amount < 1 || txtCustomer.getText().trim().isEmpty()
                        || txtTable.getText().trim().isEmpty() || lstMenu.getSelectedValue() == null)
                    throw new IllegalArgumentException();
                CafeData.item = lstMenu.getSelectedValue().toString();
                CafeData.quantity = amount;
                CafeData.customer = txtCustomer.getText();
                CafeData.table = txtTable.getText();
                CafeData.notes = txtNotes.getText();
                lblMessage.setText("Order sent to cashier.");
                new CashierPayment().setVisible(true);
            } catch (IllegalArgumentException ex) {
                lblMessage.setText("Choose an item and enter a valid name, table and quantity.");
            }
        });
    }

    private void filterMenu() {
        javax.swing.DefaultListModel<String> model = new javax.swing.DefaultListModel<>();
        String keyword = txtSearch.getText().toLowerCase();
        String category = cmbCategory.getSelectedItem().toString();
        for (CafeData.Item item : CafeData.menu)
            if (item.display().toLowerCase().contains(keyword)
                    && (category.equals("All") || category.equals(item.category)))
                model.addElement(item.display());
        lstMenu.setModel(model);
        if (model.size() > 0) lstMenu.setSelectedIndex(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        pnlScreen = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        lblTxtSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        lblCmbCategory = new javax.swing.JLabel();
        cmbCategory = new javax.swing.JComboBox<String>();
        lblMenu = new javax.swing.JLabel();
        lstMenu = new javax.swing.JList<String>();
        lblTxtCustomer = new javax.swing.JLabel();
        txtCustomer = new javax.swing.JTextField();
        lblTxtTable = new javax.swing.JLabel();
        txtTable = new javax.swing.JTextField();
        lblTxtQuantity = new javax.swing.JLabel();
        txtQuantity = new javax.swing.JTextField();
        lblTxtNotes = new javax.swing.JLabel();
        txtNotes = new javax.swing.JTextField();
        btnSend = new javax.swing.JButton();
        lblMessage = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cafe Al-Zaytoonah - Customer Menu & Order");
        setResizable(false);
        pnlScreen.setBackground(new java.awt.Color(249, 250, 248));
        pnlScreen.setPreferredSize(new java.awt.Dimension(900, 550));
        pnlScreen.setLayout(null);

        lblHeader.setFont(new java.awt.Font("SansSerif", 1, 22));
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setBackground(new java.awt.Color(27, 91, 68));
        lblHeader.setText("Cafe Al-Zaytoonah  -  Customer Menu & Order");
        lblHeader.setOpaque(true);
        lblHeader.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlScreen.add(lblHeader);
        lblHeader.setBounds(0, 0, 900, 68);

        lblTxtSearch.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtSearch.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtSearch.setText("Search Menu");
        pnlScreen.add(lblTxtSearch);
        lblTxtSearch.setBounds(38, 90, 400, 22);

        txtSearch.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtSearch.setText("");
        pnlScreen.add(txtSearch);
        txtSearch.setBounds(38, 114, 400, 38);

        lblCmbCategory.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblCmbCategory.setForeground(new java.awt.Color(35, 46, 42));
        lblCmbCategory.setText("Category");
        pnlScreen.add(lblCmbCategory);
        lblCmbCategory.setBounds(462, 90, 400, 22);

        cmbCategory.setFont(new java.awt.Font("SansSerif", 0, 15));
        cmbCategory.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] {"All", "Hot Drinks", "Cold Drinks", "Food"}));
        pnlScreen.add(cmbCategory);
        cmbCategory.setBounds(462, 114, 400, 38);

        lblMenu.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblMenu.setForeground(new java.awt.Color(35, 46, 42));
        lblMenu.setText("Menu Items (select an item)");
        pnlScreen.add(lblMenu);
        lblMenu.setBounds(38, 163, 824, 22);

        lstMenu.setFont(new java.awt.Font("SansSerif", 0, 15));
        lstMenu.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(197, 208, 202)));
        lstMenu.setListData(new String[] {"Turkish Coffee (2.00 JOD)", "Iced Latte (3.00 JOD)", "Za'atar Croissant (1.50 JOD)", "Mint Lemonade (2.25 JOD)"});
        lstMenu.setSelectedIndex(0);
        pnlScreen.add(lstMenu);
        lstMenu.setBounds(38, 188, 824, 137);

        lblTxtCustomer.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtCustomer.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtCustomer.setText("Customer Name");
        pnlScreen.add(lblTxtCustomer);
        lblTxtCustomer.setBounds(38, 343, 270, 22);

        txtCustomer.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtCustomer.setText("Omar");
        pnlScreen.add(txtCustomer);
        txtCustomer.setBounds(38, 367, 270, 38);

        lblTxtTable.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtTable.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtTable.setText("Table Number");
        pnlScreen.add(lblTxtTable);
        lblTxtTable.setBounds(328, 343, 250, 22);

        txtTable.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtTable.setText("Table 4");
        pnlScreen.add(txtTable);
        txtTable.setBounds(328, 367, 250, 38);

        lblTxtQuantity.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtQuantity.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtQuantity.setText("Quantity");
        pnlScreen.add(lblTxtQuantity);
        lblTxtQuantity.setBounds(598, 343, 264, 22);

        txtQuantity.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtQuantity.setText("2");
        pnlScreen.add(txtQuantity);
        txtQuantity.setBounds(598, 367, 264, 38);

        lblTxtNotes.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtNotes.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtNotes.setText("Notes / Sugar Level");
        pnlScreen.add(lblTxtNotes);
        lblTxtNotes.setBounds(38, 419, 540, 22);

        txtNotes.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtNotes.setText("Medium sugar, extra hot");
        pnlScreen.add(txtNotes);
        txtNotes.setBounds(38, 443, 540, 38);

        btnSend.setFont(new java.awt.Font("SansSerif", 1, 14));
        btnSend.setForeground(new java.awt.Color(255, 255, 255));
        btnSend.setBackground(new java.awt.Color(27, 91, 68));
        btnSend.setText("Send Order");
        pnlScreen.add(btnSend);
        btnSend.setBounds(598, 444, 264, 42);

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
        java.awt.EventQueue.invokeLater(() -> new CustomerMenu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnlScreen;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblTxtSearch;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JLabel lblCmbCategory;
    private javax.swing.JComboBox<String> cmbCategory;
    private javax.swing.JLabel lblMenu;
    private javax.swing.JList<String> lstMenu;
    private javax.swing.JLabel lblTxtCustomer;
    private javax.swing.JTextField txtCustomer;
    private javax.swing.JLabel lblTxtTable;
    private javax.swing.JTextField txtTable;
    private javax.swing.JLabel lblTxtQuantity;
    private javax.swing.JTextField txtQuantity;
    private javax.swing.JLabel lblTxtNotes;
    private javax.swing.JTextField txtNotes;
    private javax.swing.JButton btnSend;
    private javax.swing.JLabel lblMessage;
    // End of variables declaration//GEN-END:variables
}
