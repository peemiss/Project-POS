// นำเข้าแพ็กเกจ GUI และ Data ที่เกี่ยวข้อง
import gui.*;
import data.*;

// นำเข้า Swing และ AWT สำหรับสร้าง UI
import javax.swing.*;
import java.awt.*;
import java.io.File;

// คลาสหลักของระบบขายสินค้า
public class SalesSystem {
    // กำหนดโฟลเดอร์ที่ใช้เก็บไฟล์ข้อมูล
    private static final String DATA_DIR = "data";
    private static final String PRODUCTS_FILE = "products.txt";   // ไฟล์ข้อมูลสินค้า
    private static final String CUSTOMERS_FILE = "customers.txt"; // ไฟล์ข้อมูลลูกค้า
    private static final String PURCHASES_FILE = "purchases.txt"; // ไฟล์ข้อมูลการขาย

    // ตัวจัดการไฟล์สำหรับสินค้า ลูกค้า และการซื้อขาย
    private ProductFileManager productManager;
    private CustomerFileManager customerManager;
    private PurchaseFileManager purchaseManager;
    private JLabel colorpanel2; 
    

    // คอนสตรักเตอร์ของ SalesSystem
    public SalesSystem() {
        // สร้างไดเรกทอรี `data` ถ้ายังไม่มี
        new File(DATA_DIR).mkdirs();

        // กำหนดให้ตัวจัดการไฟล์ใช้งานไฟล์ข้อมูลที่กำหนด
        productManager = new ProductFileManager(DATA_DIR + File.separator + PRODUCTS_FILE);
        customerManager = new CustomerFileManager(DATA_DIR + File.separator + CUSTOMERS_FILE);
        purchaseManager = new PurchaseFileManager(DATA_DIR + File.separator + PURCHASES_FILE);
    


        // สร้างหน้าต่างหลักของระบบขายสินค้า
        JFrame mainWindow = new JFrame("Sales System");
        mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // ปิดโปรแกรมเมื่อปิดหน้าต่าง
        mainWindow.setSize(700, 650); // กำหนดขนาดหน้าต่าง
        mainWindow.setLocationRelativeTo(null); // จัดให้อยู่ตรงกลางหน้าจอ

        // สร้าง Panel หลักที่ใช้จัดปุ่มต่าง ๆ
        JPanel mainPanel = new JPanel(); // จัด Layout เป็น 4 แถว
        mainPanel.setBackground(Color.PINK); // กำหนดสีพื้นหลังให้ JFrame
        // กำหนดระยะห่างขอบ

        // สร้างปุ่มสำหรับเมนูหลัก
        JButton productsButton = new JButton("Product Management"); // ปุ่มจัดการสินค้า
        productsButton.setFont(new Font("Arial", Font.BOLD, 20));
        productsButton.setForeground(Color.PINK);
        productsButton.setPreferredSize(new Dimension(300,250));
        productsButton.setBackground(Color.WHITE);
        
        JButton customersButton = new JButton("Customer Management"); // ปุ่มจัดการลูกค้า
        customersButton.setPreferredSize(new Dimension(300,250));
        customersButton.setFont(new Font("Arial", Font.BOLD, 20));
        customersButton.setForeground(Color.PINK);
        customersButton.setBackground(Color.WHITE);
       
        JButton salesButton = new JButton("Sales"); // ปุ่มการขายสินค้า
        salesButton.setPreferredSize(new Dimension(300,250));
        salesButton.setBackground(Color.WHITE);
        salesButton.setFont(new Font("Arial", Font.BOLD, 20));
        salesButton.setForeground(Color.PINK);
        
        JButton reportsButton = new JButton("Reports"); // ปุ่มรายงานการขาย
        reportsButton.setPreferredSize(new Dimension(300,250));
        reportsButton.setFont(new Font("Arial", Font.BOLD, 20));
        reportsButton.setForeground(Color.PINK);
        reportsButton.setBackground(Color.WHITE);

        colorpanel2 = new JLabel("OP OPERATOR SYSTEM");
        colorpanel2.setHorizontalAlignment(SwingConstants.CENTER);
        colorpanel2.setBackground(Color.WHITE);
        colorpanel2.setFont(new Font("Arial", Font.BOLD, 20));
        colorpanel2.setForeground(Color.pink);
        colorpanel2.setPreferredSize(new Dimension(20, 65));

        // กำหนด ActionListener ให้ปุ่มต่าง ๆ เพื่อเปิดหน้าต่างที่เกี่ยวข้อง

        // ปุ่มจัดการสินค้า -> เปิดหน้าจัดการสินค้า
        productsButton.addActionListener(e -> {
            ProductManagementWindow window = new ProductManagementWindow(productManager);
            window.setVisible(true);
        });

        // ปุ่มจัดการลูกค้า -> เปิดหน้าจัดการลูกค้า
        customersButton.addActionListener(e -> {
            CustomerManagementWindow window = new CustomerManagementWindow(customerManager);
            window.setVisible(true);
        });

        // ปุ่มการขาย -> เปิดหน้าการขายสินค้า
        salesButton.addActionListener(e -> {
            SalesWindow window = new SalesWindow(productManager, customerManager, purchaseManager);
            window.setVisible(true);
        });

        // ปุ่มรายงาน -> เปิดหน้ารายงานการขาย
        reportsButton.addActionListener(e -> {
            ReportsWindow window = new ReportsWindow(purchaseManager);
            window.setVisible(true);
        });

        // เพิ่มปุ่มทั้งหมดลงใน Panel
        mainPanel.add(productsButton);
        mainPanel.add(customersButton);
        mainPanel.add(salesButton);
        mainPanel.add(reportsButton);

        // เพิ่ม Panel ลงในหน้าต่างหลัก
        
        mainWindow.add(mainPanel);
        mainWindow.add(colorpanel2, BorderLayout.NORTH);

        // แสดงหน้าต่างหลัก
        mainWindow.setVisible(true);
    }

    // เมธอด `main` สำหรับเริ่มต้นโปรแกรม
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SalesSystem(); // เรียกใช้เมธอด `start()` เพื่อเริ่มระบบ
        });
    }
}
