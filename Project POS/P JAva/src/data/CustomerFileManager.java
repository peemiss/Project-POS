package data; // กำหนดแพ็กเกจ data สำหรับจัดการไฟล์ข้อมูลลูกค้า

import model.Customer; // นำเข้าโมเดล Customer
import java.io.IOException; // นำเข้าคลาส IOException สำหรับจัดการข้อผิดพลาดเกี่ยวกับไฟล์
import java.util.ArrayList; // นำเข้า ArrayList เพื่อใช้เก็บข้อมูลลูกค้า
import java.util.List; // นำเข้า List เพื่อใช้เป็นคอลเลกชันของข้อมูล

// คลาส CustomerFileManager ใช้สำหรับจัดการข้อมูลลูกค้าโดยเก็บไว้ในไฟล์
public class CustomerFileManager extends FileManager {
    
    // คอนสตรักเตอร์ กำหนดพาธไฟล์ที่ใช้จัดเก็บข้อมูลลูกค้า
    public CustomerFileManager(String filePath) {
        super(filePath);
    }

    // เมธอดสำหรับบันทึกข้อมูลลูกค้าใหม่ลงไฟล์ (เขียนต่อท้าย)
    public void saveCustomer(Customer customer) throws IOException {
        appendToFile(customer.toString());
    }

    // เมธอดสำหรับอัปเดตข้อมูลลูกค้าในไฟล์
    public void updateCustomer(Customer customer) throws IOException {
        List<String> lines = readFromFile(); // อ่านข้อมูลลูกค้าทั้งหมดจากไฟล์
        List<String> updatedLines = new ArrayList<>(); // สร้าง List ใหม่สำหรับเก็บข้อมูลที่อัปเดต
        
        for (String line : lines) { // วนลูปตรวจสอบข้อมูลแต่ละบรรทัด
            Customer c = Customer.fromString(line); // แปลงข้อมูลจาก String เป็นอ็อบเจกต์ Customer
            if (c.getId().equals(customer.getId())) { // ถ้าพบลูกค้าที่ต้องการอัปเดต
                updatedLines.add(customer.toString()); // เพิ่มข้อมูลใหม่แทนที่ข้อมูลเดิม
            } else {
                updatedLines.add(line); // คงข้อมูลเดิมถ้าไม่ใช่ลูกค้าที่ต้องการอัปเดต
            }
        }
        
        writeToFile(updatedLines); // เขียนข้อมูลใหม่ทั้งหมดกลับลงไฟล์
    }

    // เมธอดสำหรับลบข้อมูลลูกค้าตาม ID
    public void deleteCustomer(String customerId) throws IOException {
        List<String> lines = readFromFile(); // อ่านข้อมูลลูกค้าทั้งหมดจากไฟล์
        List<String> updatedLines = new ArrayList<>(); // สร้าง List ใหม่สำหรับเก็บข้อมูลที่อัปเดต
        
        for (String line : lines) { // วนลูปตรวจสอบข้อมูลแต่ละบรรทัด
            Customer customer = Customer.fromString(line); // แปลงข้อมูลจาก String เป็นอ็อบเจกต์ Customer
            if (!customer.getId().equals(customerId)) { // ถ้าข้อมูลไม่ตรงกับ ID ที่ต้องการลบ
                updatedLines.add(line); // เพิ่มข้อมูลเดิมเข้าไปใน List ใหม่
            }
        }
        
        writeToFile(updatedLines); // เขียนข้อมูลใหม่ทั้งหมดกลับลงไฟล์ (ข้อมูลลูกค้าที่ถูกลบจะไม่อยู่ในไฟล์แล้ว)
    }

    // เมธอดสำหรับดึงข้อมูลลูกค้าทั้งหมดจากไฟล์
    public List<Customer> getAllCustomers() throws IOException {
        List<Customer> customers = new ArrayList<>(); // สร้าง List เก็บข้อมูลลูกค้า
        List<String> lines = readFromFile(); // อ่านข้อมูลลูกค้าทั้งหมดจากไฟล์
        
        for (String line : lines) { // วนลูปแปลงข้อมูลแต่ละบรรทัดเป็นอ็อบเจกต์ Customer
            customers.add(Customer.fromString(line));
        }
        
        return customers; // ส่งคืนรายการลูกค้าทั้งหมด
    }

    // เมธอดสำหรับค้นหาลูกค้าตาม ID
    public Customer getCustomerById(String customerId) throws IOException {
        List<Customer> customers = getAllCustomers(); // ดึงข้อมูลลูกค้าทั้งหมดจากไฟล์
        for (Customer customer : customers) { // วนลูปตรวจสอบลูกค้าทุกคน
            if (customer.getId().equals(customerId)) { // ถ้า ID ตรงกับที่ต้องการค้นหา
                return customer; // ส่งคืนอ็อบเจกต์ลูกค้าที่พบ
            }
        }
        return null; // ถ้าไม่พบลูกค้า ส่งคืนค่า null
    }
}
