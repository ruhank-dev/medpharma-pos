package pos;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.*;

public class posUI extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    
    private JTextField inum;
    private JTextField cname;
    private JTextField date;
    private JTextField medbrand;
    private JTextField medid;
    private JTextField medtype;
    private JTextField totalField, netTotalField, cashField, balanceField, discPercentField, discAmtField;
    private JTextField qty;
    private JTextField tp;
    private JTextField price;
    private JTextField dosage;
    private JTextField mgml;
    private JTextField qtyitem;
    private JTable medtable;
    private JTable stocktable;
    private DefaultTableModel m_table_data;
    private DefaultTableModel s_table_data;
    private JTextField textField;
    private JTextField textField_1;

    class RemoveMedicineFrame extends JFrame {
        private static final long serialVersionUID = 1L;
        private DefaultListModel<String> medListModel;
        public RemoveMedicineFrame() {
            setTitle("Remove Medicines");
            setSize(400, 300);
            setLocationRelativeTo(null);
            medListModel = new DefaultListModel<>();
            medListModel.addElement("CEDROX 1G 10S");
            medListModel.addElement("PANADOL SYRUP");
            medListModel.addElement("ULCENIL 120ML");
            medListModel.addElement("TERCICA TAB 300MG");
            medListModel.addElement("ARIX 10MG 30S");
            JList<String> medList = new JList<>(medListModel);
            JButton removeBtn = new JButton("Remove Selected");
            removeBtn.addActionListener(e -> {
                int index = medList.getSelectedIndex();
                if (index != -1) medListModel.remove(index);
            });
            JPanel panel = new JPanel(new BorderLayout());
            panel.add(new JScrollPane(medList), BorderLayout.CENTER);
            panel.add(removeBtn, BorderLayout.SOUTH);
            add(panel);
        }
    }

    class InvoiceFrame extends JFrame {
        private static final long serialVersionUID = 1L;
        public InvoiceFrame() {
            setTitle("Invoice");
            setSize(500, 650);
            setLocationRelativeTo(null);
            setLayout(new BorderLayout());

            JToolBar toolbar = new JToolBar();
            toolbar.setFloatable(false);
            JLabel zoomLbl = new JLabel("Zoom ");
            toolbar.add(zoomLbl);
            JComboBox<String> zoomBox = new JComboBox<>(new String[]{"50%", "75%", "100%", "125%", "150%"});
            zoomBox.setSelectedItem("100%");
            toolbar.add(zoomBox);
            toolbar.add(Box.createHorizontalGlue());
            JButton prevBtn = new JButton("|<");
            JButton nextBtn = new JButton(">|");
            toolbar.add(prevBtn);
            toolbar.add(nextBtn);
            add(toolbar, BorderLayout.NORTH);

            JTextPane invoicePane = new JTextPane();
            invoicePane.setEditable(false);
            invoicePane.setFont(new Font("Monospaced", Font.PLAIN, 12));
            String invoiceText =
                    "              LIOYDS PHARMACY\n" +
                    " Street 87       Islamabad Tel. (051)230 6867\n" +
                    "               Lic# 026/ICT-13\n" +
                    "-------------------------------------------\n" +
                    "Bill#: 21210              07/Jul/2018 07:55:13 PM\n" +
                    "Name:\n" +
                    "Med Description        Qty   Price   Amount\n" +
                    "-------------------------------------------\n" +
                    "CEDROX 1G 10S          4     28.34   113.36\n" +
                    "PANADOL SYRUP          4     54.64    54.64\n" +
                    "ULCENIL 120ML          1     80.00    80.00\n" +
                    "TERCICA TAB 300MG     10      9.27    92.70\n" +
                    "ARIX 10MG 30S          8      3.92    31.36\n" +
                    "-------------------------------------------\n" +
                    "Total Qty: 31               Total:    372.6\n" +
                    "Salesman: hafiz             Disc: 18.6\n" +
                    "Paid:      1000             Net Total: 300\n" +
                    "                            Balance:   700\n" +
                    "-------------------------------------------\n" +
                    "Refrigerator items & cutting strips are not\n" +
                    "refundable or exchangeable. Disc not applied\n" +
                    "on non-medicine.\n\n" +
                    "Please check all items as prescription, Thank You\n" +
                    "-------------------------------------------\n" +
                    "Software by MedPharma Islamabad\n";
            invoicePane.setText(invoiceText);
            JScrollPane scroll = new JScrollPane(invoicePane);
            add(scroll, BorderLayout.CENTER);

            JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JLabel pageLbl = new JLabel("Pages: 1");
            footerPanel.add(pageLbl);
            add(footerPanel, BorderLayout.SOUTH);
        }
    }

    class ExpiryFrame extends JFrame {
        private static final long serialVersionUID = 1L;
        public ExpiryFrame() {
            setTitle("Medicine Expiry Dates");
            setSize(400, 300);
            setLocationRelativeTo(null);
            JTextArea expiryArea = new JTextArea(
                    "Medicine       Expiry Date   Qty\n" +
                    "----------------------------------\n" +
                    "CEDROX 1G 10S   03/03/2018   200\n" +
                    "PANADOL SYRUP   05/05/2019   150\n" +
                    "ULCENIL 120ML   07/08/2018   80\n" +
                    "TERCICA TAB     10/10/2019   100\n" +
                    "ARIX 10MG 30S   12/12/2020   60"
            );
            expiryArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            expiryArea.setEditable(false);
            add(new JScrollPane(expiryArea));
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    posUI frame = new posUI();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void openInvoice() {
        SwingUtilities.invokeLater(() -> {
            InvoiceFrame invoice = new InvoiceFrame();
            invoice.setVisible(true);
        });
    }

    public posUI() {
        setTitle("MedPharma");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1060, 520);
        setLocationRelativeTo(null);
        setResizable(false);
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        contentPane.setLayout(null);
        contentPane.setBackground(new Color(220, 220, 220));
        setContentPane(contentPane);
        
        JLabel header = new JLabel("Good Morning!    Welcome to MedPharma");
        header.setFont(new Font("Tahoma", Font.PLAIN, 10));
        header.setBounds(5, 3, 250, 15);
        contentPane.add(header);
        
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 2, 2));
        menuPanel.setBounds(2, 20, 1050, 22);
        menuPanel.setBackground(new Color(192, 192, 192));
        
        String[] menus = {"IssueMedicine", "Medicine", "Administration", "Expired Medicines", 
                         "Booking", "DailySale", "Lock", "About", "Exit"};
        for (String menu : menus) {
            JButton btn = new JButton(menu);
            btn.setFont(new Font("Tahoma", Font.PLAIN, 9));
            btn.setFocusPainted(false);
            btn.setBackground(new Color(192, 192, 192));
            btn.setMargin(new Insets(2, 5, 2, 5));
            btn.setBorder(BorderFactory.createEmptyBorder(5, 25, 5, 50));
            menuPanel.add(btn);
        }
        contentPane.add(menuPanel);
        
        JLabel retail = new JLabel("MainPharma Retail");
        retail.setBounds(10, 48, 100, 15);
        retail.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(retail);
        
        JLabel bill1 = new JLabel("Bill#");
        bill1.setBounds(10, 68, 30, 18);
        bill1.setFont(new Font("Tahoma", Font.PLAIN, 9));
        bill1.setOpaque(true);
        bill1.setBackground(new Color(192, 192, 192));
        bill1.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(bill1);
        
        inum = new JTextField("21210");
        inum.setBounds(42, 68, 80, 18);
        inum.setFont(new Font("Tahoma", Font.PLAIN, 10));
        contentPane.add(inum);
        
        JLabel customer = new JLabel("Customer Name");
        customer.setBounds(130, 68, 85, 18);
        customer.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(customer);
        
        cname = new JTextField();
        cname.setBounds(218, 68, 270, 18);
        cname.setFont(new Font("Tahoma", Font.PLAIN, 10));
        contentPane.add(cname);
        
        JButton calendar = new JButton("📅");
        calendar.setBounds(492, 68, 25, 18);
        calendar.setFont(new Font("Tahoma", Font.PLAIN, 8));
        calendar.setBackground(Color.WHITE);
        calendar.setForeground(Color.GREEN);
        calendar.setMargin(new Insets(0, 0, 0, 0));
        contentPane.add(calendar);
        
        JLabel d_t = new JLabel("Date");
        d_t.setBounds(520, 68, 30, 18);
        d_t.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(d_t);

        date = new JTextField("07/Jul/2018 07:55:13 PM");
        date.setBounds(552, 68, 135, 18);
        date.setFont(new Font("Tahoma", Font.PLAIN, 9));
        date.setEditable(false);
        contentPane.add(date);
        
        JLabel ddmmyyyy = new JLabel("DD/MM/YYYY");
        ddmmyyyy.setBounds(552, 88, 80, 12);
        ddmmyyyy.setFont(new Font("Tahoma", Font.PLAIN, 8));
        contentPane.add(ddmmyyyy);
        
        JLabel pricetab1 = new JLabel("PPriceTab");
        pricetab1.setBounds(720, 65, 50, 12);
        pricetab1.setFont(new Font("Tahoma", Font.PLAIN, 9));
        pricetab1.setForeground(Color.BLACK);
        contentPane.add(pricetab1);
        
        JTextField pricetab = new JTextField("1.06");
        pricetab.setBounds(770, 63, 70, 20);
        pricetab.setFont(new Font("Tahoma", Font.PLAIN, 11));
        pricetab.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(pricetab);
        
        JTextField text1 = new JTextField("Text");
        text1.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	}
        });
        text1.setBounds(845, 63, 60, 20);
        text1.setFont(new Font("Tahoma", Font.PLAIN, 9));
        text1.setMargin(new Insets(0, 0, 0, 0));
        contentPane.add(text1);
        
        JButton new1 = new JButton("New");
        new1.setBackground(SystemColor.controlHighlight);
        new1.setBounds(910, 63, 60, 20);
        new1.setFont(new Font("Tahoma",Font.PLAIN, 9));
        new1.setForeground(Color.BLACK);
        new1.setMargin(new Insets(0, 0, 0, 0));
        contentPane.add(new1);
        
        JLabel expprice = new JLabel("Box Price   243.93");
        expprice.setBounds(720, 88, 110, 15);
        expprice.setFont(new Font("Tahoma", Font.PLAIN, 9));
        expprice.setForeground(Color.BLACK);
        contentPane.add(expprice);
        
        JLabel ot = new JLabel("OldQTY");
        ot.setBounds(825, 88, 30, 15);
        ot.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(ot);
        
        textField = new JTextField("01");
        textField.setHorizontalAlignment(SwingConstants.CENTER);
        textField.setFont(new Font("Tahoma", Font.PLAIN, 11));
        textField.setBounds(860, 88, 21, 15);
        contentPane.add(textField);
        
        textField_1 = new JTextField();
        textField_1.setFont(new Font("Tahoma", Font.PLAIN, 10));
        textField_1.setBackground(Color.LIGHT_GRAY);
        textField_1.setBounds(885, 88, 21, 15);
        contentPane.add(textField_1);
        
        JButton modify = new JButton("Modify");
        modify.setBackground(SystemColor.controlHighlight);
        modify.setBounds(915, 88, 55, 15);
        modify.setFont(new Font("Tahoma", Font.PLAIN, 9));
        modify.setMargin(new Insets(0, 0, 0, 0));
        contentPane.add(modify);
        
        JLabel medinfo = new JLabel("PANADOL TAB 500MG");
        medinfo.setBounds(10, 108, 140, 15);
        medinfo.setFont(new Font("Tahoma", Font.BOLD, 10));
        medinfo.setForeground(Color.BLUE);
        contentPane.add(medinfo);
        
        JLabel paracetamol = new JLabel("PARACETAMOLE");
        paracetamol.setBounds(310, 108, 120, 15);
        paracetamol.setFont(new Font("Tahoma", Font.PLAIN, 10));
        contentPane.add(paracetamol);
        
        int labelY = 128;
        int fieldY = 145;
        
        JLabel medname1 = new JLabel("Medicine Name (Brand)");
        medname1.setHorizontalAlignment(SwingConstants.CENTER);
        medname1.setBounds(10, 128, 195, 12);
        medname1.setFont(new Font("Tahoma", Font.PLAIN, 8));
        medname1.setOpaque(true);
        medname1.setBackground(new Color(192, 192, 192));
        medname1.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(medname1);
        
        JLabel medid1 = new JLabel("Medicine Id");
        medid1.setHorizontalAlignment(SwingConstants.CENTER);
        medid1.setBounds(210, 128, 115, 12);
        medid1.setFont(new Font("Tahoma", Font.PLAIN, 8));
        medid1.setOpaque(true);
        medid1.setBackground(new Color(192, 192, 192));
        medid1.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(medid1);
        
        JLabel medtype1 = new JLabel("Medicine Type");
        medtype1.setHorizontalAlignment(SwingConstants.CENTER);
        medtype1.setBounds(330, 128, 120, 12);
        medtype1.setFont(new Font("Tahoma", Font.PLAIN, 8));
        medtype1.setOpaque(true);
        medtype1.setBackground(new Color(192, 192, 192));
        medtype1.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(medtype1);
        
        JLabel qty1 = new JLabel("Quantity");
        qty1.setHorizontalAlignment(SwingConstants.CENTER);
        qty1.setBounds(455, 128, 60, 12);
        qty1.setFont(new Font("Tahoma", Font.PLAIN, 8));
        qty1.setOpaque(true);
        qty1.setBackground(new Color(192, 192, 192));
        qty1.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(qty1);
        
        JLabel tp1 = new JLabel("T/P");
        tp1.setHorizontalAlignment(SwingConstants.CENTER);
        tp1.setBounds(520, 128, 45, 12);
        tp1.setFont(new Font("Tahoma", Font.PLAIN, 8));
        tp1.setOpaque(true);
        tp1.setBackground(new Color(192, 192, 192));
        tp1.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(tp1);
        
        JLabel price1 = new JLabel("Price");
        price1.setHorizontalAlignment(SwingConstants.CENTER);
        price1.setBounds(570, 128, 50, 12);
        price1.setFont(new Font("Tahoma", Font.PLAIN, 8));
        price1.setOpaque(true);
        price1.setBackground(new Color(192, 192, 192));
        price1.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(price1);
        
        JLabel dosage1 = new JLabel("Dosage Descr");
        dosage1.setHorizontalAlignment(SwingConstants.CENTER);
        dosage1.setBounds(625, 128, 105, 12);
        dosage1.setFont(new Font("Tahoma", Font.PLAIN, 8));
        dosage1.setOpaque(true);
        dosage1.setBackground(new Color(192, 192, 192));
        dosage1.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(dosage1);
        
        JLabel mgml1 = new JLabel("MG ML");
        mgml1.setHorizontalAlignment(SwingConstants.CENTER);
        mgml1.setBounds(735, 128, 70, 12);
        mgml1.setFont(new Font("Tahoma", Font.PLAIN, 8));
        mgml1.setOpaque(true);
        mgml1.setBackground(new Color(192, 192, 192));
        mgml1.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(mgml1);
        
        JLabel qtyitem1 = new JLabel("Qty/Item");
        qtyitem1.setHorizontalAlignment(SwingConstants.CENTER);
        qtyitem1.setBounds(810, labelY, 55, 12);
        qtyitem1.setFont(new Font("Tahoma", Font.PLAIN, 8));
        qtyitem1.setOpaque(true);
        qtyitem1.setBackground(new Color(192, 192, 192));
        qtyitem1.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(qtyitem1);
        
        medbrand = new JTextField("pana");
        medbrand.setBounds(10, fieldY, 195, 20);
        medbrand.setBackground(Color.YELLOW);
        medbrand.setFont(new Font("Tahoma", Font.BOLD, 10));
        contentPane.add(medbrand);
        
        medid = new JTextField("3903400");
        medid.setBounds(210, fieldY, 115, 20);
        medid.setFont(new Font("Tahoma", Font.BOLD, 10));
        contentPane.add(medid);
        
        medtype = new JTextField();
        medtype.setBounds(330, fieldY, 120, 20);
        medtype.setBackground(Color.LIGHT_GRAY);
        medtype.setFont(new Font("Tahoma", Font.PLAIN, 10));
        contentPane.add(medtype);
        
        qty = new JTextField("");
        qty.setBackground(Color.YELLOW);
        qty.setBounds(455, fieldY, 60, 20);
        qty.setFont(new Font("Tahoma", Font.PLAIN, 10));
        contentPane.add(qty);
        
        tp = new JTextField();
        tp.setBackground(Color.LIGHT_GRAY);
        tp.setBounds(520, fieldY, 45, 20);
        tp.setFont(new Font("Tahoma", Font.PLAIN, 10));
        contentPane.add(tp);
        
        price = new JTextField("1.25");
        price.setHorizontalAlignment(SwingConstants.TRAILING);
        price.setBackground(Color.LIGHT_GRAY);
        price.setBounds(570, fieldY, 50, 20);
        price.setFont(new Font("Tahoma", Font.PLAIN, 10));
        contentPane.add(price);
        
        dosage = new JTextField("");
        dosage.setBackground(Color.LIGHT_GRAY);
        dosage.setBounds(625, fieldY, 105, 20);
        dosage.setFont(new Font("Tahoma", Font.PLAIN, 10));
        contentPane.add(dosage);
        
        mgml = new JTextField();
        mgml.setText("MG");
        mgml.setHorizontalAlignment(SwingConstants.CENTER);
        mgml.setBackground(Color.LIGHT_GRAY);
        mgml.setBounds(735, fieldY, 70, 20);
        mgml.setFont(new Font("Tahoma", Font.PLAIN, 10));
        contentPane.add(mgml);
        
        qtyitem = new JTextField();
        qtyitem.setHorizontalAlignment(SwingConstants.CENTER);
        qtyitem.setText("200");
        qtyitem.setBackground(Color.LIGHT_GRAY);
        qtyitem.setBounds(810, fieldY, 55, 20);
        qtyitem.setFont(new Font("Tahoma", Font.PLAIN, 10));
        contentPane.add(qtyitem);
        
        JButton save = new JButton("Save");
        save.setBackground(SystemColor.controlHighlight);
        save.setBounds(870, 135, 100, 30);
        save.setFont(new Font("Tahoma", Font.PLAIN, 9));
        save.setMargin(new Insets(0, 0, 0, 0));
        contentPane.add(save);
        
        String[] medcols = {"StockNo", "Brand_name", "Medicine_type", "Quantity", "Price_PerItem", "Amount"};
        m_table_data = new DefaultTableModel(medcols, 0);
        medtable = new JTable(m_table_data);
        medtable.setFont(new Font("Tahoma", Font.PLAIN, 9));
        medtable.setRowHeight(18);
        medtable.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 9));
        medtable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        medtable.getColumnModel().getColumn(0).setPreferredWidth(80);
        medtable.getColumnModel().getColumn(1).setPreferredWidth(180);
        medtable.getColumnModel().getColumn(2).setPreferredWidth(100);
        medtable.getColumnModel().getColumn(3).setPreferredWidth(70);
        medtable.getColumnModel().getColumn(4).setPreferredWidth(90);
        medtable.getColumnModel().getColumn(5).setPreferredWidth(80);
        
        m_table_data.addRow(new Object[]{"3902850", "CEDROX 1G 10S", "", "4", "28.34", "113.36"});
        m_table_data.addRow(new Object[]{"3906023", "ARIX 10MG 30S", "", "8", "3.92", "31.36"});
        m_table_data.addRow(new Object[]{"3904102", "TERCICA TAB 300MG 30S", "", "10", "9.27", "92.70"});
        m_table_data.addRow(new Object[]{"3903240", "ULCENIL 120ML", "", "1", "80.00", "80.00"});
        m_table_data.addRow(new Object[]{"3902974", "PANADOL SYRUP 100ML 1S", "", "1", "54.64", "54.64"});
        
        JScrollPane m_scroll = new JScrollPane(medtable);
        m_scroll.setBounds(10, 175, 440, 130);
        m_scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        contentPane.add(m_scroll);
        
        String[] stockcols = {"Stock#", "Brand Name", "Type"};
        s_table_data = new DefaultTableModel(stockcols, 0);
        stocktable = new JTable(s_table_data);
        stocktable.setFont(new Font("Tahoma", Font.PLAIN, 9));
        stocktable.setRowHeight(18);
        stocktable.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 9));
        stocktable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        
        s_table_data.addRow(new Object[]{"3902974:", "PANADOL SYRUP 100ML 1S 19-I", ""});
        s_table_data.addRow(new Object[]{"3902975:", "PANADOL DROP 20ML 1S 1C-I", ""});
        s_table_data.addRow(new Object[]{"3903400:", "PANADOL 500MG 2-A", ""});
        s_table_data.addRow(new Object[]{"3903401:", "PANADOL CF 500MG 100S 2-A", ""});
        s_table_data.addRow(new Object[]{"3904091:", "PANADOL EXTRA 130G5 2-A", ""});
        s_table_data.addRow(new Object[]{"3908730:", "PANADOL FORTE SYRUP 100ML...", ""});
        
        JScrollPane s_scroll = new JScrollPane(stocktable);
        s_scroll.setBounds(460, 175, 585, 130);
        contentPane.add(s_scroll);
        
        JButton listBtn = new JButton("List");
        listBtn.setBounds(10, 315, 55, 22);
        listBtn.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(listBtn);

        JButton barcodeBtn = new JButton("BarCode");
        barcodeBtn.setBounds(70, 315, 75, 22);
        barcodeBtn.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(barcodeBtn);

        JLabel userLbl = new JLabel("UserId/ Login");
        userLbl.setBounds(10, 342, 80, 20);
        userLbl.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(userLbl);

        JTextField userField = new JTextField("hafiz");
        userField.setBounds(95, 342, 60, 20);
        userField.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(userField);

        JLabel invLbl = new JLabel("InvNo");
        invLbl.setBounds(10, 367, 40, 20);
        invLbl.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(invLbl);

        JTextField invField = new JTextField("16");
        invField.setBounds(55, 367, 50, 20);
        invField.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(invField);

        JLabel statusLbl = new JLabel("Status");
        statusLbl.setBounds(115, 367, 40, 20);
        statusLbl.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(statusLbl);

        JTextField statusField = new JTextField();
        statusField.setBounds(160, 367, 80, 20);
        statusField.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(statusField);

        JLabel saleLbl = new JLabel("Sale Mode");
        saleLbl.setBounds(10, 392, 65, 20);
        saleLbl.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(saleLbl);

        JComboBox<String> saleBox = new JComboBox<>(new String[]{"Retail", "Wholesale", "Online"});
        saleBox.setBounds(80, 392, 100, 20);
        saleBox.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(saleBox);

        JLabel totalLbl = new JLabel("Total");
        totalLbl.setBounds(265, 315, 60, 22);
        totalLbl.setFont(new Font("Tahoma", Font.PLAIN, 9));
        totalLbl.setOpaque(true);
        totalLbl.setBackground(new Color(192, 192, 192));
        totalLbl.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(totalLbl);

        totalField = new JTextField("372.06");
        totalField.setBounds(330, 315, 100, 22);
        totalField.setFont(new Font("Tahoma", Font.PLAIN, 10));
        totalField.setBackground(Color.YELLOW);
        contentPane.add(totalField);

        JLabel discPercentLbl = new JLabel("Discount %age");
        discPercentLbl.setBounds(10, 417, 85, 20);
        discPercentLbl.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(discPercentLbl);

        discPercentField = new JTextField("5");
        discPercentField.setBounds(100, 417, 40, 20);
        discPercentField.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(discPercentField);

        JLabel discAmtLbl = new JLabel("Discount AMT");
        discAmtLbl.setBounds(10, 442, 85, 20);
        discAmtLbl.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(discAmtLbl);

        discAmtField = new JTextField("18.6");
        discAmtField.setBounds(100, 442, 80, 20);
        discAmtField.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(discAmtField);

        JLabel netTotalLbl = new JLabel("Net Total");
        netTotalLbl.setBounds(265, 342, 60, 22);
        netTotalLbl.setFont(new Font("Tahoma", Font.PLAIN, 9));
        netTotalLbl.setOpaque(true);
        netTotalLbl.setBackground(new Color(192, 192, 192));
        netTotalLbl.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(netTotalLbl);

        netTotalField = new JTextField("300");
        netTotalField.setBounds(330, 342, 100, 22);
        netTotalField.setFont(new Font("Tahoma", Font.PLAIN, 10));
        netTotalField.setBackground(Color.YELLOW);
        contentPane.add(netTotalField);

        JLabel cashLbl = new JLabel("Cash");
        cashLbl.setBounds(265, 369, 60, 22);
        cashLbl.setFont(new Font("Tahoma", Font.PLAIN, 9));
        cashLbl.setOpaque(true);
        cashLbl.setBackground(new Color(192, 192, 192));
        cashLbl.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(cashLbl);

        cashField = new JTextField("1000");
        cashField.setBounds(330, 369, 100, 22);
        cashField.setFont(new Font("Tahoma", Font.PLAIN, 10));
        cashField.setBackground(Color.YELLOW);
        contentPane.add(cashField);

        JLabel balanceLbl = new JLabel("Balance");
        balanceLbl.setBounds(265, 396, 60, 22);
        balanceLbl.setFont(new Font("Tahoma", Font.PLAIN, 9));
        balanceLbl.setOpaque(true);
        balanceLbl.setBackground(new Color(192, 192, 192));
        balanceLbl.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        contentPane.add(balanceLbl);

        balanceField = new JTextField("700.00");
        balanceField.setBounds(330, 396, 100, 22);
        balanceField.setFont(new Font("Tahoma", Font.PLAIN, 10));
        balanceField.setBackground(Color.YELLOW);
        contentPane.add(balanceField);

        JLabel invoiceUserLbl = new JLabel("Invoice User");
        invoiceUserLbl.setBounds(10, 467, 85, 20);
        invoiceUserLbl.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(invoiceUserLbl);

        JTextField invoiceUserField = new JTextField();
        invoiceUserField.setBounds(100, 467, 100, 20);
        invoiceUserField.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(invoiceUserField);

        JLabel stockLbl = new JLabel("StockQTY: 11752 ExpDate: 3/3/2018");
        stockLbl.setBounds(265, 423, 220, 20);
        stockLbl.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(stockLbl);

        JTextArea detailsArea = new JTextArea("Expiry Date   Stock#   Qty   Inv#\n3/3/2018      3903400  11752  16");
        detailsArea.setBounds(265, 448, 165, 40);
        detailsArea.setFont(new Font("Tahoma", Font.PLAIN, 8));
        detailsArea.setEditable(false);
        detailsArea.setBackground(Color.LIGHT_GRAY);
        contentPane.add(detailsArea);

        JButton expiryBtn = new JButton("Expiy Dates");
        expiryBtn.setBounds(445, 315, 95, 25);
        expiryBtn.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(expiryBtn);

        JButton calcBtn = new JButton("Calculator");
        calcBtn.setBounds(545, 315, 90, 25);
        calcBtn.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(calcBtn);

        JButton removeMedBtn = new JButton("RemoveMed");
        removeMedBtn.setBounds(640, 315, 90, 25);
        removeMedBtn.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(removeMedBtn);

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(735, 315, 75, 25);
        cancelBtn.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(cancelBtn);

        JButton printBtn = new JButton("Print");
        printBtn.setBounds(815, 315, 75, 25);
        printBtn.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(printBtn);

        JLabel printHelpLbl = new JLabel("Press F1 to get print directly");
        printHelpLbl.setBounds(445, 345, 250, 20);
        printHelpLbl.setFont(new Font("Arial", Font.ITALIC, 11));
        contentPane.add(printHelpLbl);

        JRadioButton rbPrinter = new JRadioButton("Printer");
        rbPrinter.setBounds(445, 370, 75, 20);
        rbPrinter.setFont(new Font("Tahoma", Font.PLAIN, 9));
        rbPrinter.setBackground(new Color(220, 220, 220));
        contentPane.add(rbPrinter);

        JRadioButton rbDisplay = new JRadioButton("Display");
        rbDisplay.setBounds(525, 370, 75, 20);
        rbDisplay.setFont(new Font("Tahoma", Font.PLAIN, 9));
        rbDisplay.setBackground(new Color(220, 220, 220));
        contentPane.add(rbDisplay);

        JRadioButton rbNone = new JRadioButton("None");
        rbNone.setBounds(605, 370, 65, 20);
        rbNone.setFont(new Font("Tahoma", Font.PLAIN, 9));
        rbNone.setBackground(new Color(220, 220, 220));
        contentPane.add(rbNone);

        ButtonGroup group = new ButtonGroup();
        group.add(rbPrinter);
        group.add(rbDisplay);
        group.add(rbNone);

        JButton removeBtn = new JButton("Remove");
        removeBtn.setBounds(945, 462, 90, 25);
        removeBtn.setFont(new Font("Tahoma", Font.PLAIN, 9));
        contentPane.add(removeBtn);

        printBtn.addActionListener(e -> openInvoice());

        contentPane.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                 .put(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0), "printDirect");
        contentPane.getActionMap().put("printDirect", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                openInvoice();
            }
        });

        cancelBtn.addActionListener(e -> dispose());

        removeBtn.addActionListener(e -> {
            totalField.setText("");
            netTotalField.setText("");
            cashField.setText("");
            balanceField.setText("");
            discPercentField.setText("");
            discAmtField.setText("");
        });

        expiryBtn.addActionListener(e -> new ExpiryFrame().setVisible(true));
        removeMedBtn.addActionListener(e -> new RemoveMedicineFrame().setVisible(true));
    }
}