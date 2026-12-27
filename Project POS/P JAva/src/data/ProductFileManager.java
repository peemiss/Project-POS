package data; // กำหนดแพ็กเกจ data สำหรับจัดการข้อมูลสินค้า

import model.Product; // นำเข้าคลาส Product เพื่อใช้จัดการข้อมูลสินค้า
import java.io.IOException; // นำเข้า IOException เพื่อจัดการข้อผิดพลาดเกี่ยวกับไฟล์
import java.util.ArrayList; // นำเข้า ArrayList เพื่อใช้เก็บข้อมูลรายการสินค้า
import java.util.List; // นำเข้า List เพื่อใช้เป็นคอลเลกชันของข้อมูล

// คลาส ProductFileManager ใช้สำหรับจัดการไฟล์ข้อมูลสินค้า
public class ProductFileManager extends FileManager {
    
    // คอนสตรักเตอร์ รับพาธไฟล์ที่ใช้เก็บข้อมูลสินค้า
    public ProductFileManager(String filePath) {
        super(filePath); // เรียกคอนสตรักเตอร์ของคลาสแม่ (FileManager)
    }

    // เมธอดสำหรับบันทึกข้อมูลสินค้าใหม่ลงในไฟล์
    public void saveProduct(Product product) throws IOException {
        appendToFile(product.toString()); // เพิ่มข้อมูลสินค้าเข้าไปในไฟล์
    }

    // เมธอดสำหรับอัปเดตข้อมูลสินค้าในไฟล์
    public void updateProduct(Product product) throws IOException {
        List<String> lines = readFromFile(); // อ่านข้อมูลทั้งหมดจากไฟล์
        List<String> updatedLines = new ArrayList<>(); // สร้าง List เก็บข้อมูลที่อัปเดต
        
        for (String line : lines) { // วนลูปเพื่อตรวจสอบแต่ละรายการสินค้า
            Product p = Product.fromString(line); // แปลงข้อมูลจาก String เป็น Product
            if (p.getId().equals(product.getId())) { // ถ้า ID ตรงกับสินค้าที่ต้องการอัปเดต
                updatedLines.add(product.toString()); // แทนที่ด้วยข้อมูลใหม่
            } else {
                updatedLines.add(line); // ถ้าไม่ใช่สินค้าที่ต้องอัปเดต ให้คงค่าเดิม
            }
        }
        
        writeToFile(updatedLines); // เขียนข้อมูลใหม่กลับลงในไฟล์
    }

    // เมธอดสำหรับลบข้อมูลสินค้าจากไฟล์
    public void deleteProduct(String productId) throws IOException {
        List<String> lines = readFromFile(); // อ่านข้อมูลทั้งหมดจากไฟล์
        List<String> updatedLines = new ArrayList<>(); // สร้าง List เก็บข้อมูลที่อัปเดต
        
        for (String line : lines) { // วนลูปเพื่อตรวจสอบแต่ละรายการสินค้า
            Product product = Product.fromString(line); // แปลงข้อมูลจาก String เป็น Product
            if (!product.getId().equals(productId)) { // ถ้า ID ไม่ตรงกับสินค้าที่ต้องการลบ
                updatedLines.add(line); // เก็บข้อมูลสินค้าไว้
            }
        }
        
        writeToFile(updatedLines); // เขียนข้อมูลใหม่กลับลงในไฟล์ (ลบสินค้าที่ระบุออกไป)
    }

    // เมธอดสำหรับดึงข้อมูลสินค้าทั้งหมดจากไฟล์
    public List<Product> getAllProducts() throws IOException {
        List<Product> products = new ArrayList<>(); // สร้าง List เก็บข้อมูลสินค้า
        List<String> lines = readFromFile(); // อ่านข้อมูลทั้งหมดจากไฟล์
        
        for (String line : lines) { // วนลูปเพื่อแปลงข้อมูลจาก String เป็น Product
            products.add(Product.fromString(line)); // แปลงและเพิ่มข้อมูลเข้าไปใน List
        }
        
        return products; // ส่งคืนรายการสินค้าทั้งหมด
    }

    // เมธอดสำหรับดึงข้อมูลสินค้าตามรหัสสินค้า
    public Product getProductById(String productId) throws IOException {
        List<Product> products = getAllProducts(); // ดึงข้อมูลสินค้าทั้งหมด
        for (Product product : products) { // วนลูปตรวจสอบแต่ละรายการสินค้า
            if (product.getId().equals(productId)) { // ถ้า ID ตรงกับสินค้าที่ค้นหา
                return product; // ส่งคืนสินค้าที่พบ
            }
        }
        return null; // ถ้าไม่พบสินค้า ส่งคืนค่า null
    }
}
