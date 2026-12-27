package gui; // กำหนดแพ็กเกจของ GUI

import model.Product; // นำเข้าโมเดลข้อมูลสินค้า
import data.ProductFileManager; // นำเข้าคลาสที่ใช้จัดการไฟล์ข้อมูลสินค้า
import javax.swing.*; // นำเข้า Swing สำหรับสร้าง UI
import javax.swing.table.DefaultTableModel; // นำเข้าตัวจัดการตาราง
import java.awt.*; // นำเข้าองค์ประกอบของ UI
import java.io.IOException; // นำเข้าเพื่อจัดการข้อผิดพลาดเกี่ยวกับไฟล์
import java.util.List; // นำเข้า List สำหรับเก็บข้อมูลสินค้า


// คลาส ProductManagementWindow ใช้สำหรับจัดการข้อมูลสินค้า
public class ProductManagementWindow extends BaseWindow {
    private ProductFileManager productManager; // ตัวจัดการข้อมูลสินค้า
    private JTable productTable; // ตารางแสดงผลสินค้า
    private DefaultTableModel tableModel; // โมเดลข้อมูลของตาราง
    private JTextField idField, nameField, priceField, stockField; // ช่องกรอกข้อมูลสินค้า

    // คอนสตรักเตอร์ กำหนดค่าพื้นฐานและเรียกใช้เมธอด setupUI() และ loadProducts()
    public ProductManagementWindow(ProductFileManager productManager) {
        super("Product Management"); // ตั้งชื่อหน้าต่างว่า "Product Management"
        this.productManager = productManager; // กำหนดตัวจัดการข้อมูลสินค้า
        setupUI(); // เรียกเมธอดสร้าง UI
        loadProducts(); // โหลดข้อมูลสินค้า
    }

    static{
        UIManager.put("Panel.background", Color.PINK);
        }
        
    // เมธอดสำหรับสร้าง UI
    private void setupUI() {
        // สร้างแผงกรอกข้อมูล
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5)); // ใช้ GridLayout (4 แถว 2 คอลัมน์)
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // กำหนดขอบของแผง
        formPanel.setBackground(Color.pink);

        // สร้างช่องกรอกข้อมูลสินค้า
        idField = new JTextField();
        nameField = new JTextField();
        priceField = new JTextField();
        stockField = new JTextField();

        // เพิ่มองค์ประกอบลงในแผง
        JLabel idLabel = new JLabel("Product ID:");
        idLabel.setForeground(Color.white);
        formPanel.add(idLabel);
        formPanel.add(idField);
        
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setForeground(Color.white);
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        
        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setForeground(Color.white);
        formPanel.add(priceLabel);
        formPanel.add(priceField);
        
        JLabel stockLabel = new JLabel("Stock:");
        stockLabel.setForeground(Color.white);
        formPanel.add(stockLabel);
        formPanel.add(stockField);

        // สร้างตารางแสดงสินค้า
        String[] columns = {"ID", "Name", "Price", "Stock"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // ไม่อนุญาตให้แก้ไขข้อมูลในตาราง
            }
        };

        productTable = new JTable(tableModel); // สร้างตารางโดยใช้โมเดลที่กำหนด
        productTable.setForeground(Color.pink);
        productTable.setBackground(Color.white);
        JScrollPane scrollPane = new JScrollPane(productTable); // ใส่ตารางใน ScrollPane

        // เพิ่มแผงกรอกข้อมูลและตารางลงในหน้าต่าง
        contentPanel.add(formPanel, BorderLayout.NORTH); // แสดงแผงกรอกข้อมูลที่ด้านบน
        contentPanel.add(scrollPane, BorderLayout.CENTER); // แสดงตารางที่ตรงกลาง
        


        // สร้างปุ่มต่างๆ
        JButton addButton = new JButton("Add Product"); // ปุ่มเพิ่มสินค้า
        addButton.setBackground(Color.white);
        addButton.setForeground(Color.pink);
        JButton updateButton = new JButton("Update Product"); // ปุ่มอัปเดตสินค้า
        updateButton.setBackground(Color.white);
        updateButton.setForeground(Color.pink);
        JButton deleteButton = new JButton("Delete Product"); // ปุ่มลบสินค้า
        deleteButton.setBackground(Color.white);
        deleteButton.setForeground(Color.pink);
        JButton clearButton = new JButton("Clear Form"); // ปุ่มล้างข้อมูล
        clearButton.setBackground(Color.white);
        clearButton.setForeground(Color.pink);


        // เพิ่มตัวฟังค์ชันให้ปุ่ม
        addButton.addActionListener(e -> addProduct()); // กดปุ่มแล้วเพิ่มสินค้า
        updateButton.addActionListener(e -> updateProduct()); // กดปุ่มแล้วอัปเดตสินค้า
        deleteButton.addActionListener(e -> deleteProduct()); // กดปุ่มแล้วลบสินค้า
        clearButton.addActionListener(e -> clearForm()); // กดปุ่มแล้วล้างข้อมูล

        // เพิ่มปุ่มลงในหน้าต่าง
        addButton(addButton);
        addButton(updateButton);
        addButton(deleteButton);
        addButton(clearButton);

        // เพิ่มตัวฟังค์ชันให้ตาราง เมื่อเลือกแถวจะแสดงข้อมูลในช่องกรอก
        productTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = productTable.getSelectedRow();
                if (row != -1) {
                    idField.setText((String) tableModel.getValueAt(row, 0));
                    nameField.setText((String) tableModel.getValueAt(row, 1));
                    priceField.setText(tableModel.getValueAt(row, 2).toString());
                    stockField.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });
    }

    // เมธอดสำหรับโหลดข้อมูลสินค้าลงในตาราง
    private void loadProducts() {
        try {
            List<Product> products = productManager.getAllProducts(); // ดึงข้อมูลสินค้าทั้งหมด
            tableModel.setRowCount(0); // ล้างข้อมูลเก่า
            for (Product product : products) { // วนลูปเพิ่มข้อมูลสินค้าในตาราง
                tableModel.addRow(new Object[]{
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    product.getStock()
                });
            }
        } catch (IOException e) {
            showError("Error loading products: " + e.getMessage()); // แจ้งข้อผิดพลาดเกี่ยวกับไฟล์
        }
    }

    // เมธอดสำหรับเพิ่มสินค้า
    private void addProduct() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int stock = Integer.parseInt(stockField.getText().trim());

            if (id.isEmpty() || name.isEmpty()) {
                showError("Please fill in all fields");
                return;
            }

            Product product = new Product(id, name, price, stock);
            productManager.saveProduct(product);
            loadProducts();
            clearForm();
            showSuccess("Product added successfully");
        } catch (NumberFormatException e) {
            showError("Please enter valid numbers for price and stock");
        } catch (IOException e) {
            showError("Error adding product: " + e.getMessage());
        }
    }

    // เมธอดสำหรับอัปเดตข้อมูลสินค้า
    private void updateProduct() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int stock = Integer.parseInt(stockField.getText().trim());

            if (id.isEmpty() || name.isEmpty()) {
                showError("Please fill in all fields");
                return;
            }

            Product product = new Product(id, name, price, stock);
            productManager.updateProduct(product);
            loadProducts();
            clearForm();
            showSuccess("Product updated successfully");
        } catch (NumberFormatException e) {
            showError("Please enter valid numbers for price and stock");
        } catch (IOException e) {
            showError("Error updating product: " + e.getMessage());
        }
    }

    // เมธอดสำหรับลบสินค้า
    private void deleteProduct() {
        try {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                showError("Please select a product to delete");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this product?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                productManager.deleteProduct(id);
                loadProducts();
                clearForm();
                showSuccess("Product deleted successfully");
            }
        } catch (IOException e) {
            showError("Error deleting product: " + e.getMessage());
        }
    }

    // เมธอดสำหรับล้างข้อมูลในฟอร์ม
    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        priceField.setText("");
        stockField.setText("");
        productTable.clearSelection();
    }
}
