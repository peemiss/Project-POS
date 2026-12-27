package data; // กำหนดแพ็กเกจ data สำหรับจัดการข้อมูล

import model.Purchase; // นำเข้าคลาส Purchase เพื่อใช้จัดการข้อมูลการซื้อ
import java.io.IOException; // นำเข้า IOException เพื่อจัดการข้อผิดพลาดเกี่ยวกับไฟล์
import java.util.ArrayList; // นำเข้า ArrayList เพื่อใช้เก็บข้อมูลรายการซื้อ
import java.util.List; // นำเข้า List เพื่อใช้เป็นคอลเลกชันของข้อมูล
import java.time.LocalDate; // นำเข้า LocalDate เพื่อใช้จัดการวันที่

// คลาส PurchaseFileManager ใช้สำหรับจัดการไฟล์ข้อมูลการซื้อสินค้า
public class PurchaseFileManager extends FileManager {
    
    // คอนสตรักเตอร์ รับพาธไฟล์ที่ใช้เก็บข้อมูลการซื้อ
    public PurchaseFileManager(String filePath) {
        super(filePath); // เรียกคอนสตรักเตอร์ของคลาสแม่ (FileManager)
    }

    // เมธอดสำหรับบันทึกข้อมูลการซื้อใหม่ลงในไฟล์
    public void savePurchase(Purchase purchase) throws IOException {
        appendToFile(purchase.toString()); // เพิ่มข้อมูลการซื้อเข้าไปในไฟล์
    }

    // เมธอดสำหรับดึงข้อมูลการซื้อทั้งหมดจากไฟล์
    public List<Purchase> getAllPurchases() throws IOException {
        List<Purchase> purchases = new ArrayList<>(); // สร้าง List เก็บข้อมูลการซื้อ
        List<String> lines = readFromFile(); // อ่านข้อมูลทั้งหมดจากไฟล์
        
        for (String line : lines) { // วนลูปเพื่อแปลงข้อมูลจาก String เป็น Purchase
            purchases.add(Purchase.fromString(line)); // แปลงและเพิ่มข้อมูลเข้าไปใน List
        }
        
        return purchases; // ส่งคืนรายการข้อมูลการซื้อทั้งหมด
    }

    // เมธอดสำหรับดึงข้อมูลการซื้อจากรหัสลูกค้า
    public List<Purchase> getPurchasesByCustomerId(String customerId) throws IOException {
        List<Purchase> customerPurchases = new ArrayList<>(); // สร้าง List เก็บข้อมูลการซื้อของลูกค้ารายนั้น
        List<Purchase> allPurchases = getAllPurchases(); // ดึงข้อมูลการซื้อทั้งหมด
        
        for (Purchase purchase : allPurchases) { // วนลูปตรวจสอบรายการซื้อแต่ละรายการ
            if (purchase.getCustomerId().equals(customerId)) { // ถ้าตรงกับรหัสลูกค้า
                customerPurchases.add(purchase); // เพิ่มเข้าไปในรายการซื้อของลูกค้ารายนั้น
            }
        }
        
        return customerPurchases; // ส่งคืนรายการการซื้อของลูกค้าตามรหัสที่ระบุ
    }

    // เมธอดสำหรับดึงข้อมูลการซื้อจากวันที่ที่ระบุ
    public List<Purchase> getPurchasesByDate(LocalDate date) throws IOException {
        List<Purchase> dailyPurchases = new ArrayList<>(); // สร้าง List เก็บข้อมูลการซื้อของวันนั้น
        List<Purchase> allPurchases = getAllPurchases(); // ดึงข้อมูลการซื้อทั้งหมด
        
        for (Purchase purchase : allPurchases) { // วนลูปตรวจสอบรายการซื้อแต่ละรายการ
            if (purchase.getPurchaseDate().toLocalDate().equals(date)) { // ถ้าวันที่ตรงกับวันที่ระบุ
                dailyPurchases.add(purchase); // เพิ่มเข้าไปในรายการซื้อของวันนั้น
            }
        }
        
        return dailyPurchases; // ส่งคืนรายการการซื้อของวันนั้น
    }

    // เมธอดสำหรับคำนวณยอดขายรวมตามวันที่ที่ระบุ
    public double getTotalSalesByDate(LocalDate date) throws IOException {
        List<Purchase> dailyPurchases = getPurchasesByDate(date); // ดึงข้อมูลการซื้อของวันนั้น
        double total = 0.0; // กำหนดยอดขายเริ่มต้นเป็น 0
        
        for (Purchase purchase : dailyPurchases) { // วนลูปคำนวณยอดขายรวม
            total += purchase.getTotalPrice(); // บวกยอดขายแต่ละรายการเข้ากับยอดรวม
        }
        
        return total; // ส่งคืนยอดขายรวมของวันนั้น
    }

    // เมธอดสำหรับคำนวณยอดขายรวมตามรหัสลูกค้า
    public double getTotalSalesByCustomer(String customerId) throws IOException {
        List<Purchase> customerPurchases = getPurchasesByCustomerId(customerId); // ดึงข้อมูลการซื้อของลูกค้ารายนั้น
        double total = 0.0; // กำหนดยอดขายเริ่มต้นเป็น 0
        
        for (Purchase purchase : customerPurchases) { // วนลูปคำนวณยอดขายรวมของลูกค้า
            total += purchase.getTotalPrice(); // บวกยอดขายแต่ละรายการเข้ากับยอดรวม
        }
        
        return total; // ส่งคืนยอดขายรวมของลูกค้ารายนั้น
    }
}
