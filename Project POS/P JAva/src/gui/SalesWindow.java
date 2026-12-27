package gui; // ประกาศแพ็กเกจที่ใช้สำหรับ GUI (Graphical User Interface)

import model.Product; // นำเข้า Product class จากแพ็กเกจ model
import model.Customer; // นำเข้า Customer class จากแพ็กเกจ model
import model.Purchase; // นำเข้า Purchase class จากแพ็กเกจ model
import data.ProductFileManager; // นำเข้า ProductFileManager class จากแพ็กเกจ data
import data.CustomerFileManager; // นำเข้า CustomerFileManager class จากแพ็กเกจ data
import data.PurchaseFileManager; // นำเข้า PurchaseFileManager class จากแพ็กเกจ data

import javax.swing.*; // นำเข้าไลบรารีสำหรับ GUI ของ Java
import javax.swing.table.DefaultTableModel; // นำเข้า DefaultTableModel สำหรับจัดการตารางข้อมูล
import java.awt.*; // นำเข้าไลบรารีสำหรับจัดการ layout ของ GUI
import java.io.IOException; // นำเข้า IOException สำหรับจัดการข้อผิดพลาดที่เกี่ยวข้องกับ I/O
import java.util.ArrayList; // นำเข้า ArrayList สำหรับเก็บรายการสินค้าในตะกร้า
import java.util.List; // นำเข้า List สำหรับการจัดการรายการ
import java.util.UUID; // นำเข้า UUID สำหรับสร้างรหัสประจำตัวของการซื้อ

public class SalesWindow extends BaseWindow { // สร้างคลาส SalesWindow ที่สืบทอดมาจาก BaseWindow
    private ProductFileManager productManager; // ตัวแปรสำหรับจัดการสินค้า
    private CustomerFileManager customerManager; // ตัวแปรสำหรับจัดการลูกค้า
    private PurchaseFileManager purchaseManager; // ตัวแปรสำหรับจัดการการซื้อ
    private JTable productTable; // ตารางแสดงรายการสินค้า
    private JTable cartTable; // ตารางแสดงสินค้าที่เลือกไว้ในตะกร้า
    private DefaultTableModel productTableModel; // โมเดลของตารางสินค้า
    private DefaultTableModel cartTableModel; // โมเดลของตารางตะกร้าสินค้า
    private JTextField customerIdField; // ช่องป้อนรหัสลูกค้า
    private JTextField quantityField; // ช่องป้อนจำนวนสินค้าที่ต้องการซื้อ
    private List<CartItem> cartItems; // รายการสินค้าในตะกร้า
    private double totalAmount; // ราคารวมของสินค้าที่อยู่ในตะกร้า
    private JLabel Quantity;
    private JLabel Customer;

    static{
    UIManager.put("Panel.background", Color.PINK);
    }

    // คลาสภายในสำหรับเก็บข้อมูลของสินค้าที่ถูกเพิ่มลงตะกร้า
    private static class CartItem {
        String productId; // รหัสสินค้า
        String productName; // ชื่อสินค้า
        double price; // ราคาสินค้า
        int quantity; // จำนวนสินค้าที่ซื้อ
        double total; // ราคารวมของสินค้าชิ้นนั้น

        // คอนสตรักเตอร์ของ CartItem
        CartItem(String productId, String productName, double price, int quantity) {
            this.productId = productId;
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
            this.total = price * quantity; // คำนวณราคารวม
        }
    }

    // คอนสตรักเตอร์ของ SalesWindow
    public SalesWindow(ProductFileManager productManager, CustomerFileManager customerManager, PurchaseFileManager purchaseManager) {
        super("Sales"); // เรียกคอนสตรักเตอร์ของคลาสแม่ (BaseWindow)
        this.productManager = productManager; // กำหนดตัวจัดการสินค้า
        this.customerManager = customerManager; // กำหนดตัวจัดการลูกค้า
        this.purchaseManager = purchaseManager; // กำหนดตัวจัดการการซื้อ
        this.cartItems = new ArrayList<>(); // กำหนดรายการตะกร้าเป็นอาร์เรย์ว่าง
        this.totalAmount = 0.0; // กำหนดราคารวมเริ่มต้นเป็น 0
        setupUI(); // เรียกเมธอดเพื่อสร้าง UI
        loadProducts(); // โหลดข้อมูลสินค้า
    }

    private void setupUI() { // เมธอดสำหรับสร้าง UI
        JPanel leftPanel = new JPanel(new BorderLayout()); // สร้าง panel ซ้าย
        JPanel rightPanel = new JPanel(new BorderLayout()); // สร้าง panel ขวา
        JPanel customerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT)); // สร้าง panel สำหรับข้อมูลลูกค้า
        customerPanel.setBackground(Color.PINK);
        JPanel cartPanel = new JPanel(new BorderLayout()); // สร้าง panel สำหรับตะกร้าสินค้า
       
        

        // สร้างช่องป้อนรหัสลูกค้า
        customerIdField = new JTextField(15);
        Customer = new JLabel();
        Customer.setText("Customer : ");
        Customer.setForeground(Color.WHITE); 
        customerPanel.add(Customer);
        customerPanel.add(customerIdField);
        
        

        // สร้างตารางสินค้า
        String[] productColumns = {"ID", "Name", "Price", "Stock"};
        productTableModel = new DefaultTableModel(productColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // ไม่ให้แก้ไขค่าในตารางสินค้า
            }
        };
        productTable = new JTable(productTableModel);
        productTable.setForeground(Color.pink);
        productTable.setBackground(Color.white);
        JScrollPane productScrollPane = new JScrollPane(productTable);

        // สร้างตารางตะกร้าสินค้า
        String[] cartColumns = {"Product", "Price", "Quantity", "Total"};
        cartTableModel = new DefaultTableModel(cartColumns, 0)  {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // ไม่ให้แก้ไขค่าในตารางตะกร้าสินค้า
            }
        };
        cartTable = new JTable(cartTableModel);
        cartTable.setForeground(Color.pink);
        cartTable.setBackground(Color.white);
        JScrollPane cartScrollPane = new JScrollPane(cartTable);
        
        

        // ส่วนเพิ่มสินค้าในตะกร้า
        JPanel addToCartPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        quantityField = new JTextField(5);
        JButton addToCartButton = new JButton("Add to Cart");
        addToCartButton.setBackground(Color.white);
        addToCartButton.setForeground(Color.pink);
        addToCartButton.addActionListener(e -> addToCart()); // กดปุ่มแล้วเรียกเมธอด addToCart()
        Quantity = new JLabel();
        Quantity.setText("Quantity:");
        Quantity.setForeground(Color.white);
        addToCartPanel.add(Quantity);
        addToCartPanel.add(quantityField);
        addToCartPanel.add(addToCartButton);

        // ส่วนแสดงราคารวม
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalPanel.setBackground(Color.pink);
        JLabel totalLabel = new JLabel("Total: $0.00");
        totalLabel.setForeground(Color.WHITE);
        totalPanel.add(totalLabel);

        // ปุ่มควบคุมตะกร้าสินค้า
        JPanel cartButtonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        cartButtonsPanel.setBackground(Color.pink);
        JButton removeButton = new JButton("Remove Item");
        removeButton.setBackground(Color.WHITE);
        removeButton.setForeground(Color.pink);
        JButton checkoutButton = new JButton("Checkout");
        checkoutButton.setBackground(Color.WHITE);
        checkoutButton.setForeground(Color.pink);
        JButton clearCartButton = new JButton("Clear Cart");
        clearCartButton.setBackground(Color.WHITE);
        clearCartButton.setForeground(Color.pink);

        removeButton.addActionListener(e -> removeFromCart()); // ลบสินค้าจากตะกร้า
        checkoutButton.addActionListener(e -> checkout()); // ชำระเงิน
        clearCartButton.addActionListener(e -> clearCart()); // ล้างตะกร้า

        cartButtonsPanel.add(removeButton);
        cartButtonsPanel.add(clearCartButton);
        cartButtonsPanel.add(checkoutButton);

        // เพิ่มส่วนประกอบเข้า panel
        leftPanel.add(customerPanel, BorderLayout.NORTH);
        leftPanel.add(productScrollPane, BorderLayout.CENTER);
        leftPanel.add(addToCartPanel, BorderLayout.SOUTH);

        cartPanel.add(cartScrollPane, BorderLayout.CENTER);
        cartPanel.add(totalPanel, BorderLayout.NORTH);
        cartPanel.add(cartButtonsPanel, BorderLayout.SOUTH);

        rightPanel.add(cartPanel);

        contentPanel.add(leftPanel, BorderLayout.WEST);
        contentPanel.add(rightPanel, BorderLayout.CENTER);

        // เพิ่มตัวฟังค์ชั่นที่ใช้ในการเลือกสินค้าในตาราง
productTable.getSelectionModel().addListSelectionListener(e -> {
    if (!e.getValueIsAdjusting()) { // ตรวจสอบว่าการเปลี่ยนแปลงการเลือกเสร็จสมบูรณ์แล้วหรือไม่
        int row = productTable.getSelectedRow(); // รับค่าของแถวที่ถูกเลือก
        if (row != -1) { // ถ้ามีแถวที่ถูกเลือก
            quantityField.setText("1"); // ตั้งค่าจำนวนสินค้าให้เป็น 1 โดยอัตโนมัติ
        }
    }
});

// เพิ่มตัวฟังค์ชั่นสำหรับการเลือกสินค้าในตะกร้า
cartTable.getSelectionModel().addListSelectionListener(e -> {
    if (!e.getValueIsAdjusting()) { // ตรวจสอบว่าการเปลี่ยนแปลงการเลือกเสร็จสมบูรณ์แล้วหรือไม่
        int row = cartTable.getSelectedRow(); // รับค่าของแถวที่ถูกเลือก
        if (row != -1) {
            // เปิดใช้งานปุ่มลบสินค้า (โค้ดนี้ยังไม่ถูกเพิ่ม)
            }
        }
    });
}

// ฟังก์ชันสำหรับโหลดข้อมูลสินค้าทั้งหมด
private void loadProducts() {
    try {
        List<Product> products = productManager.getAllProducts(); // ดึงรายการสินค้าทั้งหมดจาก productManager
        productTableModel.setRowCount(0); // ล้างข้อมูลเก่าในตารางสินค้า
        for (Product product : products) { // วนลูปเพิ่มสินค้าลงในตาราง
            productTableModel.addRow(new Object[]{
                product.getId(), // รหัสสินค้า
                product.getName(), // ชื่อสินค้า
                product.getPrice(), // ราคาสินค้า
                product.getStock() // จำนวนสินค้าคงเหลือ
            });
        }
    } catch (IOException e) {
        showError("Error loading products: " + e.getMessage()); // แสดงข้อความข้อผิดพลาดหากโหลดสินค้าไม่สำเร็จ
    }
}

// ฟังก์ชันสำหรับเพิ่มสินค้าเข้าไปในตะกร้า
private void addToCart() {
    try {
        int row = productTable.getSelectedRow(); // รับค่าของแถวที่ถูกเลือกในตารางสินค้า
        if (row == -1) { // ตรวจสอบว่ามีการเลือกสินค้าหรือไม่
            showError("Please select a product"); // แจ้งเตือนให้เลือกสินค้า
            return;
        }

        // ดึงข้อมูลสินค้าจากตาราง
        String productId = (String) productTableModel.getValueAt(row, 0); // รหัสสินค้า
        String productName = (String) productTableModel.getValueAt(row, 1); // ชื่อสินค้า
        double price = (double) productTableModel.getValueAt(row, 2); // ราคา
        int stock = (int) productTableModel.getValueAt(row, 3); // จำนวนคงเหลือ
        int quantity = Integer.parseInt(quantityField.getText().trim()); // รับค่าจำนวนสินค้าที่ต้องการซื้อ

        if (quantity <= 0) { // ตรวจสอบว่าจำนวนต้องมากกว่า 0
            showError("Please enter a valid quantity");
            return;
        }

        if (quantity > stock) { // ตรวจสอบว่าสินค้าในคลังพอหรือไม่
            showError("Not enough stock available");
            return;
        }

        // เพิ่มสินค้าเข้าไปในตะกร้า
        CartItem item = new CartItem(productId, productName, price, quantity);
        cartItems.add(item);
        updateCartDisplay(); // อัปเดตหน้าจอแสดงผลของตะกร้า
        quantityField.setText("1"); // รีเซ็ตช่องใส่จำนวนสินค้า
        productTable.clearSelection(); // ล้างการเลือกสินค้า
    } catch (NumberFormatException e) {
        showError("Please enter a valid quantity");
    }
}

// ฟังก์ชันสำหรับลบสินค้าจากตะกร้า
private void removeFromCart() {
    int row = cartTable.getSelectedRow(); // รับค่าของแถวที่ถูกเลือกในตะกร้า
    if (row == -1) { // ตรวจสอบว่ามีการเลือกสินค้าหรือไม่
        showError("Please select an item to remove");
        return;
    }

    cartItems.remove(row); // ลบสินค้านั้นออกจากรายการตะกร้า
    updateCartDisplay(); // อัปเดตตะกร้าใหม่
}

// ฟังก์ชันสำหรับล้างสินค้าทั้งหมดในตะกร้า
private void clearCart() {
    cartItems.clear(); // เคลียร์สินค้าทั้งหมดจากรายการตะกร้า
    updateCartDisplay(); // อัปเดตหน้าจอแสดงผลของตะกร้า
}

// ฟังก์ชันสำหรับอัปเดตตารางตะกร้าและราคารวม
private void updateCartDisplay() {
    cartTableModel.setRowCount(0); // ล้างข้อมูลตะกร้าเก่า
    totalAmount = 0.0; // รีเซ็ตราคารวมเป็น 0

    for (CartItem item : cartItems) { // วนลูปเพิ่มสินค้าในตะกร้าลงในตาราง
        cartTableModel.addRow(new Object[]{
            item.productName, // ชื่อสินค้า
            item.price, // ราคาต่อหน่วย
            item.quantity, // จำนวนที่ซื้อ
            item.total // ราคารวมต่อรายการสินค้า
        });
        totalAmount += item.total; // คำนวณราคารวมของตะกร้าทั้งหมด
    }

    // อัปเดตข้อความของราคารวม
    JLabel totalLabel = (JLabel) ((JPanel) cartTable.getParent().getParent().getComponent(0)).getComponent(0);
    totalLabel.setText(String.format("Total: $%.2f", totalAmount));
}

// ฟังก์ชันสำหรับดำเนินการซื้อสินค้า (Checkout)
private void checkout() {
    try {
        String customerId = customerIdField.getText().trim(); // รับค่ารหัสลูกค้า
        if (customerId.isEmpty()) { // ตรวจสอบว่ากรอกรหัสลูกค้าหรือไม่
            showError("Please enter a customer ID");
            return;
        }

        Customer customer = customerManager.getCustomerById(customerId); // ตรวจสอบว่าลูกค้ามีอยู่จริงหรือไม่
        if (customer == null) {
            showError("Customer not found");
            return;
        }

        if (cartItems.isEmpty()) { // ตรวจสอบว่ามีสินค้าในตะกร้าหรือไม่
            showError("Cart is empty");
            return;
        }

        // วนลูปดำเนินการซื้อสินค้าทั้งหมดในตะกร้า
        for (CartItem item : cartItems) {
            Product product = productManager.getProductById(item.productId); // ดึงข้อมูลสินค้า
            if (product == null) { // ตรวจสอบว่าสินค้ามีอยู่จริงหรือไม่
                showError("Product not found: " + item.productId);
                return;
            }

            // อัปเดตสต็อกสินค้า
            product.setStock(product.getStock() - item.quantity);
            productManager.updateProduct(product);

            // สร้างรายการซื้อ
            String purchaseId = UUID.randomUUID().toString();
            Purchase purchase = new Purchase(purchaseId, customerId, item.productId, item.quantity, item.total);
            purchaseManager.savePurchase(purchase); // บันทึกข้อมูลการซื้อ
        }

        showSuccess("Purchase completed successfully"); // แจ้งเตือนว่าการซื้อสำเร็จ
        clearCart(); // ล้างตะกร้าหลังจากซื้อเสร็จ
        customerIdField.setText(""); // ล้างข้อมูลลูกค้า
        loadProducts(); // โหลดข้อมูลสินค้าใหม่
    } catch (IOException e) {
        showError("Error processing purchase" + e.getMessage()); // แสดงข้อความข้อผิดพลาดหากเกิดปัญหา
    }

    }
}