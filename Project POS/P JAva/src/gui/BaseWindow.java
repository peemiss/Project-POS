package gui; // กำหนดแพ็กเกจของ GUI

import javax.swing.*; // นำเข้า Swing สำหรับสร้าง UI
import java.awt.*; // นำเข้าองค์ประกอบของ UI เช่น Layout และ Panels
import java.awt.event.WindowAdapter; // นำเข้า WindowAdapter สำหรับจัดการเหตุการณ์ของหน้าต่าง
import java.awt.event.WindowEvent; // นำเข้า WindowEvent สำหรับตรวจจับการปิดหน้าต่าง

// คลาส BaseWindow ใช้เป็นโครงสร้างพื้นฐานของหน้าต่าง GUI
public class BaseWindow extends JFrame {
    protected JPanel mainPanel; // แผงหลักของหน้าต่าง
    protected JPanel contentPanel; // แผงสำหรับเนื้อหา
    protected JPanel buttonPanel; // แผงสำหรับปุ่มต่างๆ

    // คอนสตรักเตอร์ของ BaseWindow รับค่าชื่อหน้าต่าง
    public BaseWindow(String title) {
        super(title); // กำหนดชื่อของหน้าต่างโดยเรียกใช้คอนสตรักเตอร์ของ JFrame
        initializeComponents(); // เรียกเมธอดสำหรับตั้งค่าคอมโพเนนต์
    }

    // เมธอด initializeComponents ใช้กำหนดค่าพื้นฐานของหน้าต่าง
    protected void initializeComponents() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // ตั้งค่าให้ปิดเฉพาะหน้าต่างนี้ ไม่ปิดโปรแกรมทั้งหมด
        setSize(800, 600); // กำหนดขนาดหน้าต่างเป็น 800x600 พิกเซล
        setLocationRelativeTo(null); // กำหนดให้หน้าต่างเปิดขึ้นที่กึ่งกลางหน้าจอ

        mainPanel = new JPanel(new BorderLayout()); // สร้างแผงหลักโดยใช้ BorderLayout
        mainPanel.setBackground(Color.pink);
        contentPanel = new JPanel(new BorderLayout()); // สร้างแผงเนื้อหาโดยใช้ BorderLayout
        contentPanel.setBackground(Color.pink);
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT)); // สร้างแผงปุ่มโดยใช้ FlowLayout และจัดให้อยู่ทางขวา
        buttonPanel.setBackground(Color.pink);

        mainPanel.add(contentPanel, BorderLayout.CENTER); // เพิ่ม contentPanel ตรงกลางของ mainPanel
        mainPanel.add(buttonPanel, BorderLayout.SOUTH); // เพิ่ม buttonPanel ด้านล่างของ mainPanel

        add(mainPanel); // เพิ่ม mainPanel เข้าไปในหน้าต่าง

        // เพิ่มตัวฟังค์ชันเพื่อตรวจจับการปิดหน้าต่าง
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose(); // คืนทรัพยากรและปิดหน้าต่าง
            }
        });
    }

    // เมธอด addButton ใช้เพิ่มปุ่มเข้าไปใน buttonPanel
    protected void addButton(JButton button) {
        buttonPanel.add(button); // เพิ่มปุ่มลงในแผงปุ่ม
    }

    // เมธอด showMessage ใช้แสดงกล่องข้อความ
    protected void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType); // แสดงข้อความผ่าน JOptionPane
    }

    // เมธอด showError ใช้แสดงกล่องข้อความแจ้งข้อผิดพลาด
    protected void showError(String message) {
        showMessage(message, "Error", JOptionPane.ERROR_MESSAGE); // เรียกใช้ showMessage โดยกำหนดให้เป็นข้อความแจ้งข้อผิดพลาด
    }

    // เมธอด showSuccess ใช้แสดงกล่องข้อความแจ้งความสำเร็จ
    protected void showSuccess(String message) {
        showMessage(message, "Success", JOptionPane.INFORMATION_MESSAGE); // เรียกใช้ showMessage โดยกำหนดให้เป็นข้อความแจ้งความสำเร็จ
    }
}
