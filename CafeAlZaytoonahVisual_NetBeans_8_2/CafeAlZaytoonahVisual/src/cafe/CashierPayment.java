package cafe;

public class CashierPayment extends javax.swing.JFrame {

    public CashierPayment() {
        initComponents();
        setupActions();
    }

    private void setupActions() {
        cmbItem.removeAllItems();
        for (CafeData.Item item : CafeData.menu) cmbItem.addItem(item.display());
        cmbItem.setSelectedItem(CafeData.item);
        txtItemQuantity.setText(String.valueOf(CafeData.quantity));
        calculate();
        cmbItem.addActionListener(e -> { paid = false; calculate(); });
        txtItemQuantity.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { paid = false; calculate(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { paid = false; calculate(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { paid = false; calculate(); }
        });
        txtPaid.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { paid = false; }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { paid = false; }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { paid = false; }
        });
        cmbPayment.addActionListener(e -> paid = false);
        btnConfirm.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(txtPaid.getText().trim());
                double total = calculate();
                if (!Double.isFinite(amount) || total <= 0 || amount < total)
                    throw new NumberFormatException();
                paid = true;
                lblMessage.setText("Payment confirmed. Change: " + CafeData.money(amount-total) + " JOD");
            } catch (NumberFormatException ex) { lblMessage.setText("Enter a valid payment amount."); }
        });
        btnBarista.addActionListener(e -> {
            if (paid) {
                CafeData.status = "Preparing";
                lblMessage.setText("Order sent to barista.");
                new BaristaManager().setVisible(true);
            } else lblMessage.setText("Confirm payment first.");
        });
        btnCancel.addActionListener(e -> {
            paid = false; txtItemQuantity.setText("1"); txtPaid.setText("");
            lblMessage.setText("Order cancelled.");
        });
    }

    private boolean paid;
    private double calculate() {
        try {
            int quantity = Integer.parseInt(txtItemQuantity.getText());
            CafeData.Item item = CafeData.find(String.valueOf(cmbItem.getSelectedItem()));
            if (quantity < 1 || item == null) throw new NumberFormatException();
            double total = item.price * quantity;
            txtTotal.setText(CafeData.money(total));
            txtSummary.setText(item.name + " x " + quantity + " = " + CafeData.money(total)
                + " JOD\nCustomer: " + CafeData.customer + " | " + CafeData.table + "\nNotes: " + CafeData.notes);
            return total;
        } catch (NumberFormatException e) { txtTotal.setText(""); txtSummary.setText("Enter a valid item quantity."); return -1; }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        pnlScreen = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        lblTxtOrderId = new javax.swing.JLabel();
        txtOrderId = new javax.swing.JTextField();
        lblCmbItem = new javax.swing.JLabel();
        cmbItem = new javax.swing.JComboBox<String>();
        lblTxtItemQuantity = new javax.swing.JLabel();
        txtItemQuantity = new javax.swing.JTextField();
        lblSummary = new javax.swing.JLabel();
        txtSummary = new javax.swing.JTextArea();
        lblTxtTotal = new javax.swing.JLabel();
        txtTotal = new javax.swing.JTextField();
        lblCmbPayment = new javax.swing.JLabel();
        cmbPayment = new javax.swing.JComboBox<String>();
        lblTxtPaid = new javax.swing.JLabel();
        txtPaid = new javax.swing.JTextField();
        btnConfirm = new javax.swing.JButton();
        btnBarista = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        lblMessage = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cafe Al-Zaytoonah - Cashier Order & Payment");
        setResizable(false);
        pnlScreen.setBackground(new java.awt.Color(249, 250, 248));
        pnlScreen.setPreferredSize(new java.awt.Dimension(900, 550));
        pnlScreen.setLayout(null);

        lblHeader.setFont(new java.awt.Font("SansSerif", 1, 22));
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setBackground(new java.awt.Color(27, 91, 68));
        lblHeader.setText("Cafe Al-Zaytoonah  -  Cashier Order & Payment");
        lblHeader.setOpaque(true);
        lblHeader.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlScreen.add(lblHeader);
        lblHeader.setBounds(0, 0, 900, 68);

        lblTxtOrderId.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtOrderId.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtOrderId.setText("Order ID");
        pnlScreen.add(lblTxtOrderId);
        lblTxtOrderId.setBounds(38, 90, 258, 22);

        txtOrderId.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtOrderId.setText("ORD-105");
        txtOrderId.setEditable(false);
        pnlScreen.add(txtOrderId);
        txtOrderId.setBounds(38, 114, 258, 38);

        lblCmbItem.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblCmbItem.setForeground(new java.awt.Color(35, 46, 42));
        lblCmbItem.setText("Select Item");
        pnlScreen.add(lblCmbItem);
        lblCmbItem.setBounds(316, 90, 288, 22);

        cmbItem.setFont(new java.awt.Font("SansSerif", 0, 15));
        cmbItem.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] {"Turkish Coffee (2.00 JOD)", "Iced Latte (3.00 JOD)", "Za'atar Croissant (1.50 JOD)", "Mint Lemonade (2.25 JOD)"}));
        pnlScreen.add(cmbItem);
        cmbItem.setBounds(316, 114, 288, 38);

        lblTxtItemQuantity.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtItemQuantity.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtItemQuantity.setText("Item Quantity");
        pnlScreen.add(lblTxtItemQuantity);
        lblTxtItemQuantity.setBounds(624, 90, 238, 22);

        txtItemQuantity.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtItemQuantity.setText("2");
        pnlScreen.add(txtItemQuantity);
        txtItemQuantity.setBounds(624, 114, 238, 38);

        lblSummary.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblSummary.setForeground(new java.awt.Color(35, 46, 42));
        lblSummary.setText("Order Summary");
        pnlScreen.add(lblSummary);
        lblSummary.setBounds(38, 166, 824, 22);

        txtSummary.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtSummary.setBackground(new java.awt.Color(255, 255, 255));
        txtSummary.setText("Turkish Coffee x 2 = 4.00 JOD\nCustomer: Omar | Table 4\nNotes: Medium sugar, extra hot");
        txtSummary.setEditable(false);
        txtSummary.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(197, 208, 202)));
        pnlScreen.add(txtSummary);
        txtSummary.setBounds(38, 190, 824, 116);

        lblTxtTotal.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtTotal.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtTotal.setText("Total Price (JOD)");
        pnlScreen.add(lblTxtTotal);
        lblTxtTotal.setBounds(38, 323, 258, 22);

        txtTotal.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtTotal.setText("4.00");
        txtTotal.setEditable(false);
        pnlScreen.add(txtTotal);
        txtTotal.setBounds(38, 347, 258, 38);

        lblCmbPayment.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblCmbPayment.setForeground(new java.awt.Color(35, 46, 42));
        lblCmbPayment.setText("Payment Method");
        pnlScreen.add(lblCmbPayment);
        lblCmbPayment.setBounds(316, 323, 288, 22);

        cmbPayment.setFont(new java.awt.Font("SansSerif", 0, 15));
        cmbPayment.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] {"Cash", "Card"}));
        pnlScreen.add(cmbPayment);
        cmbPayment.setBounds(316, 347, 288, 38);

        lblTxtPaid.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTxtPaid.setForeground(new java.awt.Color(35, 46, 42));
        lblTxtPaid.setText("Paid Amount (JOD)");
        pnlScreen.add(lblTxtPaid);
        lblTxtPaid.setBounds(624, 323, 238, 22);

        txtPaid.setFont(new java.awt.Font("SansSerif", 0, 15));
        txtPaid.setText("10.00");
        pnlScreen.add(txtPaid);
        txtPaid.setBounds(624, 347, 238, 38);

        btnConfirm.setFont(new java.awt.Font("SansSerif", 1, 14));
        btnConfirm.setForeground(new java.awt.Color(255, 255, 255));
        btnConfirm.setBackground(new java.awt.Color(27, 91, 68));
        btnConfirm.setText("Confirm Payment");
        pnlScreen.add(btnConfirm);
        btnConfirm.setBounds(38, 426, 258, 42);

        btnBarista.setFont(new java.awt.Font("SansSerif", 1, 14));
        btnBarista.setForeground(new java.awt.Color(255, 255, 255));
        btnBarista.setBackground(new java.awt.Color(27, 91, 68));
        btnBarista.setText("Send to Barista");
        pnlScreen.add(btnBarista);
        btnBarista.setBounds(316, 426, 288, 42);

        btnCancel.setFont(new java.awt.Font("SansSerif", 1, 14));
        btnCancel.setForeground(new java.awt.Color(27, 91, 68));
        btnCancel.setBackground(new java.awt.Color(255, 255, 255));
        btnCancel.setText("Cancel");
        pnlScreen.add(btnCancel);
        btnCancel.setBounds(624, 426, 238, 42);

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
        java.awt.EventQueue.invokeLater(() -> new CashierPayment().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnlScreen;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblTxtOrderId;
    private javax.swing.JTextField txtOrderId;
    private javax.swing.JLabel lblCmbItem;
    private javax.swing.JComboBox<String> cmbItem;
    private javax.swing.JLabel lblTxtItemQuantity;
    private javax.swing.JTextField txtItemQuantity;
    private javax.swing.JLabel lblSummary;
    private javax.swing.JTextArea txtSummary;
    private javax.swing.JLabel lblTxtTotal;
    private javax.swing.JTextField txtTotal;
    private javax.swing.JLabel lblCmbPayment;
    private javax.swing.JComboBox<String> cmbPayment;
    private javax.swing.JLabel lblTxtPaid;
    private javax.swing.JTextField txtPaid;
    private javax.swing.JButton btnConfirm;
    private javax.swing.JButton btnBarista;
    private javax.swing.JButton btnCancel;
    private javax.swing.JLabel lblMessage;
    // End of variables declaration//GEN-END:variables
}
