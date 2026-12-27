// กำหนดแพ็กเกจที่คลาสนี้อยู่ (model)
package model;

// นำเข้าไลบรารีที่ใช้สำหรับจัดการวันที่และเวลา
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// คลาส Purchase ใช้แทนข้อมูลการซื้อสินค้า
public class Purchase {
    // กำหนดตัวแปรสำหรับเก็บข้อมูลการซื้อ
    private String purchaseId;  // รหัสการซื้อ
    private String customerId;  // รหัสลูกค้า
    private String productId;   // รหัสสินค้า
    private int quantity;       // จำนวนสินค้าที่ซื้อ
    private double totalPrice;  // ราคารวม
    private LocalDateTime purchaseDate; // วันที่และเวลาที่ซื้อสินค้า

    // คอนสตรักเตอร์ (Constructor) สำหรับสร้างออบเจ็กต์การซื้อสินค้า
    public Purchase(String purchaseId, String customerId, String productId, int quantity, double totalPrice) {
        this.purchaseId = purchaseId;  // กำหนดรหัสการซื้อ
        this.customerId = customerId;  // กำหนดรหัสลูกค้า
        this.productId = productId;    // กำหนดรหัสสินค้า
        this.quantity = quantity;      // กำหนดจำนวนสินค้าที่ซื้อ
        this.totalPrice = totalPrice;  // กำหนดราคารวม
        this.purchaseDate = LocalDateTime.now(); // กำหนดวันที่และเวลาปัจจุบันเป็นวันที่ซื้อ
    }

    // เมธอด Getters สำหรับดึงค่าของแต่ละตัวแปร
    public String getPurchaseId() {
        return purchaseId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public LocalDateTime getPurchaseDate() {
        return purchaseDate;
    }

    // เมธอดแปลงข้อมูลเป็นสตริง (ใช้เมื่อบันทึกลงไฟล์)
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"); // กำหนดรูปแบบวันที่
        return purchaseId + "," + customerId + "," + productId + "," + quantity + "," + 
               totalPrice + "," + purchaseDate.format(formatter); // แปลงเป็นข้อความ CSV
    }

    // เมธอดแปลงข้อความเป็นออบเจ็กต์ Purchase (ใช้เมื่ออ่านจากไฟล์)
    public static Purchase fromString(String line) {
        String[] parts = line.split(","); // แยกข้อความด้วยเครื่องหมาย `,`
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"); // กำหนดรูปแบบวันที่
        Purchase purchase = new Purchase(
            parts[0],  // รหัสการซื้อ
            parts[1],  // รหัสลูกค้า
            parts[2],  // รหัสสินค้า
            Integer.parseInt(parts[3]),  // จำนวนสินค้าที่ซื้อ (แปลงจาก String เป็น int)
            Double.parseDouble(parts[4]) // ราคารวม (แปลงจาก String เป็น double)
        );
        purchase.purchaseDate = LocalDateTime.parse(parts[5], formatter); // แปลงข้อความวันที่เป็น LocalDateTime
        return purchase;
    }
}
