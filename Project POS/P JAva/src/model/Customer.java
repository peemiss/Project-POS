// กำหนดแพ็กเกจที่คลาสนี้อยู่ (model)
package model;

// คลาส Customer ใช้แทนข้อมูลลูกค้า
public class Customer {
    // กำหนดตัวแปรสำหรับเก็บข้อมูลลูกค้า
    private String id;          // รหัสลูกค้า
    private String name;        // ชื่อลูกค้า
    private String phoneNumber; // เบอร์โทรศัพท์ลูกค้า

    // คอนสตรักเตอร์ (Constructor) สำหรับสร้างออบเจ็กต์ลูกค้า
    public Customer(String id, String name, String phoneNumber) {
        this.id = id;               // กำหนดรหัสลูกค้า
        this.name = name;           // กำหนดชื่อลูกค้า
        this.phoneNumber = phoneNumber; // กำหนดเบอร์โทรศัพท์ลูกค้า
    }

    // เมธอด Getters และ Setters สำหรับเข้าถึงและแก้ไขค่าของแต่ละตัวแปร
    public String getId() {
        return id; // คืนค่ารหัสลูกค้า
    }

    public void setId(String id) {
        this.id = id; // กำหนดรหัสลูกค้าใหม่
    }

    public String getName() {
        return name; // คืนค่าชื่อลูกค้า
    }

    public void setName(String name) {
        this.name = name; // กำหนดชื่อลูกค้าใหม่
    }

    public String getPhoneNumber() {
        return phoneNumber; // คืนค่าเบอร์โทรศัพท์ลูกค้า
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber; // กำหนดเบอร์โทรศัพท์ลูกค้าใหม่
    }

    // เมธอดแปลงข้อมูลลูกค้าเป็นสตริง (ใช้เมื่อบันทึกลงไฟล์)
    @Override
    public String toString() {
        return id + "," + name + "," + phoneNumber; // แปลงเป็นข้อความ CSV
    }

    // เมธอดแปลงข้อความเป็นออบเจ็กต์ Customer (ใช้เมื่ออ่านจากไฟล์)
    public static Customer fromString(String line) {
        String[] parts = line.split(","); // แยกข้อความด้วยเครื่องหมาย `,`
        return new Customer(
            parts[0], // รหัสลูกค้า
            parts[1], // ชื่อลูกค้า
            parts[2]  // เบอร์โทรศัพท์ลูกค้า
        );
    }
}
