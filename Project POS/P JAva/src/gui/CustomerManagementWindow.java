package gui; // กำหนดแพ็กเกจของ GUI

import model.Customer; // นำเข้าโมเดลข้อมูลลูกค้า
import data.CustomerFileManager; // นำเข้าคลาสที่ใช้จัดการไฟล์ข้อมูลลูกค้า
import javax.swing.*; // นำเข้า Swing สำหรับสร้าง UI
import javax.swing.table.DefaultTableModel; // นำเข้าตัวจัดการตาราง
import java.awt.*; // นำเข้าองค์ประกอบของ UI
import java.io.IOException; // นำเข้าเพื่อจัดการข้อผิดพลาดเกี่ยวกับไฟล์
import java.util.List; // นำเข้า List สำหรับเก็บข้อมูลลูกค้า

// คลาส CustomerManagementWindow ใช้สำหรับจัดการข้อมูลลูกค้า
public class CustomerManagementWindow extends BaseWindow {
    private CustomerFileManager customerManager; // ตัวจัดการข้อมูลลูกค้า
    private JTable customerTable; // ตารางแสดงผลลูกค้า
    private DefaultTableModel tableModel; // โมเดลข้อมูลของตาราง
    private JTextField idField, nameField, phoneField; // ช่องกรอกข้อมูลลูกค้า
    private JLabel  Customer, Name, Phone;
    // คอนสตรักเตอร์ กำหนดค่าพื้นฐานและเรียกใช้เมธอด setupUI() และ loadCustomers()
    public CustomerManagementWindow(CustomerFileManager customerManager) {
        super("Customer Management"); // ตั้งชื่อหน้าต่างว่า "Customer Management"
        this.customerManager = customerManager; // กำหนดตัวจัดการข้อมูลลูกค้า
        setupUI(); // เรียกเมธอดสร้าง UI
        loadCustomers(); // โหลดข้อมูลลูกค้า
    }
    
    
    static{
        UIManager.put("Panel.background", Color.PINK);
        }

    // เมธอดสำหรับสร้าง UI
    private void setupUI() {
        // สร้างแผงกรอกข้อมูล
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 5, 5)); // ใช้ GridLayout (3 แถว 2 คอลัมน์)
        formPanel.setBackground(Color.PINK);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // กำหนดขอบของแผง

        // สร้างช่องกรอกข้อมูลลูกค้า
        idField = new JTextField();
        nameField = new JTextField();
        phoneField = new JTextField();
        Customer = new JLabel();
        Name = new JLabel();
        Phone = new JLabel();

        Customer.setText("Customer ID:");
        Customer.setForeground(Color.WHITE);

        Name.setText("Name:");
        Name.setForeground(Color.WHITE);
        
        Phone.setText("Phone Number:");
        Phone.setForeground(Color.WHITE);

        // เพิ่มองค์ประกอบลงในแผง
        
        
        formPanel.add(Customer);
        formPanel.add(idField);
        formPanel.add(Name);
        formPanel.add(nameField);
        formPanel.add(Phone);
        formPanel.add(phoneField);

        // สร้างตารางแสดงลูกค้า
        String[] columns = {"ID", "Name", "Phone Number"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // ไม่อนุญาตให้แก้ไขข้อมูลในตาราง
            }
        };

        customerTable = new JTable(tableModel); // สร้างตารางโดยใช้โมเดลที่กำหนด
        customerTable.setBackground(Color.white);
        customerTable.setForeground(Color.pink);
        JScrollPane scrollPane = new JScrollPane(customerTable); // ใส่ตารางใน ScrollPane

        // เพิ่มแผงกรอกข้อมูลและตารางลงในหน้าต่าง
        contentPanel.add(formPanel, BorderLayout.NORTH); // แสดงแผงกรอกข้อมูลที่ด้านบน
        contentPanel.add(scrollPane, BorderLayout.CENTER); // แสดงตารางที่ตรงกลาง

        // สร้างปุ่มต่างๆ
        JButton addButton = new JButton("Add Customer"); // ปุ่มเพิ่มลูกค้า
        addButton.setBackground(Color.white);
        addButton.setForeground(Color.pink);
        JButton updateButton = new JButton("Update Customer"); // ปุ่มอัปเดตลูกค้า
        updateButton.setBackground(Color.white);
        updateButton.setForeground(Color.pink);
        JButton deleteButton = new JButton("Delete Customer"); // ปุ่มลบลูกค้า
        deleteButton.setBackground(Color.white);
        deleteButton.setForeground(Color.pink);
        JButton clearButton = new JButton("Clear Form"); // ปุ่มล้างข้อมูล
        clearButton.setBackground(Color.white);
        clearButton.setForeground(Color.pink);


        // เพิ่มตัวฟังค์ชันให้ปุ่ม
        addButton.addActionListener(e -> addCustomer()); // กดปุ่มแล้วเพิ่มลูกค้า
        updateButton.addActionListener(e -> updateCustomer()); // กดปุ่มแล้วอัปเดตลูกค้า
        deleteButton.addActionListener(e -> deleteCustomer()); // กดปุ่มแล้วลบลูกค้า
        clearButton.addActionListener(e -> clearForm()); // กดปุ่มแล้วล้างข้อมูล

        // เพิ่มปุ่มลงในหน้าต่าง
        addButton(addButton);
        addButton(updateButton);
        addButton(deleteButton);
        addButton(clearButton);

        // เพิ่มตัวฟังค์ชันให้ตาราง เมื่อเลือกแถวจะแสดงข้อมูลในช่องกรอก
        customerTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = customerTable.getSelectedRow();
                if (row != -1) {
                    idField.setText((String) tableModel.getValueAt(row, 0));
                    nameField.setText((String) tableModel.getValueAt(row, 1));
                    phoneField.setText((String) tableModel.getValueAt(row, 2));
                }
            }
        });
    }

    // เมธอดสำหรับโหลดข้อมูลลูกค้าลงในตาราง
    private void loadCustomers() {
        try {
            List<Customer> customers = customerManager.getAllCustomers(); // ดึงข้อมูลลูกค้าทั้งหมด
            tableModel.setRowCount(0); // ล้างข้อมูลเก่า
            for (Customer customer : customers) { // วนลูปเพิ่มข้อมูลลูกค้าในตาราง
                tableModel.addRow(new Object[]{
                    customer.getId(),
                    customer.getName(),
                    customer.getPhoneNumber()
                });
            }
        } catch (IOException e) {
            showError("Error loading customers: " + e.getMessage()); // แจ้งข้อผิดพลาดเกี่ยวกับไฟล์
        }
    }

    // เมธอดสำหรับเพิ่มลูกค้า
    private void addCustomer() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || phone.isEmpty()) {
                showError("Please fill in all fields");
                return;
            }

            Customer customer = new Customer(id, name, phone);
            customerManager.saveCustomer(customer);
            loadCustomers();
            clearForm();
            showSuccess("Customer added successfully");
        } catch (IOException e) {
            showError("Error adding customer: " + e.getMessage());
        }
    }

    // เมธอดสำหรับอัปเดตข้อมูลลูกค้า
    private void updateCustomer() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || phone.isEmpty()) {
                showError("Please fill in all fields");
                return;
            }

            Customer customer = new Customer(id, name, phone);
            customerManager.updateCustomer(customer);
            loadCustomers();
            clearForm();
            showSuccess("Customer updated successfully");
        } catch (IOException e) {
            showError("Error updating customer: " + e.getMessage());
        }
    }

    // เมธอดสำหรับลบลูกค้า
    private void deleteCustomer() {
        try {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                showError("Please select a customer to delete");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this customer?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                customerManager.deleteCustomer(id);
                loadCustomers();
                clearForm();
                showSuccess("Customer deleted successfully");
            }
        } catch (IOException e) {
            showError("Error deleting customer: " + e.getMessage());
        }
    }

    // เมธอดสำหรับล้างข้อมูลในฟอร์ม
    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        customerTable.clearSelection();
    }
}
