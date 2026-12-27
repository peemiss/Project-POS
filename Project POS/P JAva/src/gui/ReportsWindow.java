package gui; // กำหนดแพ็กเกจของ GUI

import model.Purchase; // นำเข้าโมเดลข้อมูลการซื้อ
import data.PurchaseFileManager; // นำเข้าคลาสที่ใช้จัดการไฟล์ข้อมูลการซื้อ
import javax.swing.*; // นำเข้า Swing สำหรับสร้าง UI
import javax.swing.table.DefaultTableModel; // นำเข้าตัวจัดการตาราง
import java.awt.*; // นำเข้าองค์ประกอบของ UI
import java.io.IOException; // นำเข้าเพื่อจัดการข้อผิดพลาดเกี่ยวกับไฟล์
import java.time.LocalDate; // นำเข้าเพื่อจัดการวันที่
import java.time.format.DateTimeFormatter; // นำเข้าเพื่อกำหนดรูปแบบวันที่
import java.util.List; // นำเข้า List สำหรับเก็บข้อมูล


// คลาส ReportsWindow ใช้สำหรับแสดงรายงานการซื้อสินค้า
public class ReportsWindow extends BaseWindow {
    private PurchaseFileManager purchaseManager; // ตัวจัดการข้อมูลการซื้อ
    private JTable reportTable; // ตารางแสดงผลรายงาน
    private DefaultTableModel tableModel; // โมเดลข้อมูลของตาราง
    private JTextField dateField; // ช่องกรอกวันที่
    private JTextField customerIdField; // ช่องกรอกรหัสลูกค้า
    private JLabel ONE;
    private JLabel TWO;
    // คอนสตรักเตอร์ กำหนดค่าพื้นฐานและเรียกใช้เมธอด setupUI()
    public ReportsWindow(PurchaseFileManager purchaseManager) {
        super("Purchase Reports"); // ตั้งชื่อหน้าต่างว่า "Purchase Reports"
        this.purchaseManager = purchaseManager; // กำหนดตัวจัดการข้อมูลการซื้อ
        setupUI(); // เรียกเมธอดสร้าง UI
    }

    static{
        UIManager.put("Panel.background", Color.PINK);
        }

        


    // เมธอดสำหรับสร้าง UI
    private void setupUI() {
        // สร้างแผงตัวกรองข้อมูล
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT)); // ใช้ FlowLayout จัดตำแหน่งซ้าย
        filterPanel.setBackground(Color.pink);
        dateField = new JTextField(10); // ช่องกรอกวันที่ ขนาด 10 ตัวอักษร
        customerIdField = new JTextField(10); // ช่องกรอกรหัสลูกค้า ขนาด 10 ตัวอักษร
        JButton generateReportButton = new JButton("Generate Report"); // ปุ่มสร้างรายงาน
        generateReportButton.setBackground(Color.white);
        generateReportButton.setForeground(Color.pink);
        JButton clearButton = new JButton("Clear"); // ปุ่มล้างข้อมูล
        clearButton.setBackground(Color.WHITE);
        clearButton.setForeground(Color.pink);
        ONE = new JLabel();
        ONE.setText("Date (yyyy-MM-dd):");
        ONE.setForeground(Color.WHITE);
        TWO = new JLabel();
        TWO.setForeground(Color.white);
        TWO.setText("Customer ID:");

        // เพิ่มองค์ประกอบต่างๆ ลงในแผงตัวกรอง
      
        filterPanel.add(ONE);
        filterPanel.add(dateField);
        filterPanel.add(TWO);
        filterPanel.add(customerIdField);
        filterPanel.add(generateReportButton);
        filterPanel.add(clearButton);

        // กำหนดคอลัมน์ของตารางรายงาน
        String[] columns = {"Purchase ID", "Customer ID", "Product ID", "Quantity", "Total", "Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // ไม่อนุญาตให้แก้ไขข้อมูลในตาราง
            }
        };

        reportTable = new JTable(tableModel); // สร้างตารางโดยใช้โมเดลที่กำหนด
        reportTable.setBackground(Color.white);
        reportTable.setForeground(Color.pink);
        JScrollPane scrollPane = new JScrollPane(reportTable); // ใส่ตารางใน ScrollPane

        // เพิ่มแผงตัวกรองและตารางลงในหน้าต่าง
        contentPanel.add(filterPanel, BorderLayout.NORTH); // แสดงตัวกรองที่ด้านบน
        contentPanel.add(scrollPane, BorderLayout.CENTER); // แสดงตารางที่ตรงกลาง

        // เพิ่มตัวฟังค์ชันให้ปุ่ม
        generateReportButton.addActionListener(e -> generateReport()); // กดปุ่มแล้วสร้างรายงาน
        clearButton.addActionListener(e -> clearReport()); // กดปุ่มแล้วล้างรายงาน

        // สร้างแผงแสดงยอดรวม
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT)); // จัดตำแหน่งขวา
        JLabel totalLabel = new JLabel("Total Sales: $0.00"); // ป้ายกำกับแสดงยอดรวม
        totalLabel.setBackground(Color.pink);
        totalLabel.setForeground(Color.white);
        totalPanel.add(totalLabel);
        contentPanel.add(totalPanel, BorderLayout.SOUTH); // แสดงยอดรวมที่ด้านล่าง
    }

    // เมธอดสำหรับสร้างรายงานตามเงื่อนไขที่เลือก
    private void generateReport() {
        try {
            String dateStr = dateField.getText().trim(); // รับค่าวันที่จากช่องป้อนข้อมูล
            String customerId = customerIdField.getText().trim(); // รับค่ารหัสลูกค้า
            List<Purchase> purchases; // สร้างตัวแปรสำหรับเก็บรายการซื้อ

            if (!dateStr.isEmpty()) { // ถ้ามีการป้อนวันที่
                LocalDate date = LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd")); // แปลง String เป็น LocalDate
                purchases = purchaseManager.getPurchasesByDate(date); // ดึงข้อมูลตามวันที่
            } else if (!customerId.isEmpty()) { // ถ้ามีการป้อนรหัสลูกค้า
                purchases = purchaseManager.getPurchasesByCustomerId(customerId); // ดึงข้อมูลตามรหัสลูกค้า
            } else {
                purchases = purchaseManager.getAllPurchases(); // ถ้าไม่มีเงื่อนไข ใช้ข้อมูลทั้งหมด
            }

            displayPurchases(purchases); // แสดงข้อมูลในตาราง
        } catch (IOException e) {
            showError("Error generating report: " + e.getMessage()); // แจ้งข้อผิดพลาดเกี่ยวกับไฟล์
        } catch (Exception e) {
            showError("Invalid date format. Please use yyyy-MM-dd"); // แจ้งข้อผิดพลาดรูปแบบวันที่
        }
    }

    // เมธอดสำหรับแสดงผลข้อมูลการซื้อในตาราง
    private void displayPurchases(List<Purchase> purchases) {
        tableModel.setRowCount(0); // ล้างข้อมูลตารางเก่า
        double totalSales = 0.0; // ตั้งค่ายอดขายรวมเป็น 0

        for (Purchase purchase : purchases) { // วนลูปเพิ่มข้อมูลการซื้อในตาราง
            tableModel.addRow(new Object[]{
                purchase.getPurchaseId(), // รหัสการซื้อ
                purchase.getCustomerId(), // รหัสลูกค้า
                purchase.getProductId(), // รหัสสินค้า
                purchase.getQuantity(), // จำนวนที่ซื้อ
                purchase.getTotalPrice(), // ราคารวม
                purchase.getPurchaseDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) // วันที่และเวลาการซื้อ
            });
            totalSales += purchase.getTotalPrice(); // คำนวณยอดขายรวม
        }

        // อัปเดตป้ายกำกับยอดขายรวม
        JLabel totalLabel = (JLabel) ((JPanel) contentPanel.getComponent(2)).getComponent(0);
        totalLabel.setText(String.format("Total Sales: $%.2f", totalSales));
    }

    // เมธอดสำหรับล้างข้อมูลรายงาน
    private void clearReport() {
        tableModel.setRowCount(0); // ล้างข้อมูลในตาราง
        dateField.setText(""); // ล้างช่องป้อนวันที่
        customerIdField.setText(""); // ล้างช่องป้อนรหัสลูกค้า
        JLabel totalLabel = (JLabel) ((JPanel) contentPanel.getComponent(2)).getComponent(0);
        totalLabel.setText("Total Sales: $0.00"); // รีเซ็ตยอดขายรวมเป็น 0
    }
}
