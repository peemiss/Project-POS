// กำหนดแพ็กเกจที่คลาสนี้อยู่ (model)
package model;

// คลาส Product ใช้แทนข้อมูลสินค้า
public class Product {
    // กำหนดตัวแปรสำหรับเก็บข้อมูลสินค้า
    private String id;     // รหัสสินค้า
    private String name;   // ชื่อสินค้า
    private double price;  // ราคาสินค้า
    private int stock;     // จำนวนสินค้าคงเหลือในสต็อก

    // คอนสตรักเตอร์ (Constructor) สำหรับสร้างออบเจ็กต์สินค้า
    public Product(String id, String name, double price, int stock) {
        this.id = id;         // กำหนดรหัสสินค้า
        this.name = name;     // กำหนดชื่อสินค้า
        this.price = price;   // กำหนดราคาสินค้า
        this.stock = stock;   // กำหนดจำนวนสินค้าคงเหลือ
    }

    // เมธอด Getters และ Setters สำหรับเข้าถึงและแก้ไขค่าของแต่ละตัวแปร
    public String getId() {
        return id; // คืนค่ารหัสสินค้า
    }

    public void setId(String id) {
        this.id = id; // กำหนดรหัสสินค้าใหม่
    }

    public String getName() {
        return name; // คืนค่าชื่อสินค้า
    }

    public void setName(String name) {
        this.name = name; // กำหนดชื่อสินค้าใหม่
    }

    public double getPrice() {
        return price; // คืนค่าราคาสินค้า
    }

    public void setPrice(double price) {
        this.price = price; // กำหนดราคาสินค้าใหม่
    }

    public int getStock() {
        return stock; // คืนค่าจำนวนสินค้าคงเหลือ
    }

    public void setStock(int stock) {
        this.stock = stock; // กำหนดจำนวนสินค้าคงเหลือใหม่
    }

    // เมธอดแปลงข้อมูลสินค้าเป็นสตริง (ใช้เมื่อบันทึกลงไฟล์)
    @Override
    public String toString() {
        return id + "," + name + "," + price + "," + stock; // แปลงเป็นข้อความ CSV
    }

    // เมธอดแปลงข้อความเป็นออบเจ็กต์ Product (ใช้เมื่ออ่านจากไฟล์)
    public static Product fromString(String line) {
        String[] parts = line.split(","); // แยกข้อความด้วยเครื่องหมาย `,`
        return new Product(
            parts[0],  // รหัสสินค้า
            parts[1],  // ชื่อสินค้า
            Double.parseDouble(parts[2]), // ราคาสินค้า (แปลงจาก String เป็น double)
            Integer.parseInt(parts[3]) // จำนวนสินค้าคงเหลือ (แปลงจาก String เป็น int)
        );
    }
}
