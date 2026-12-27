package data; // กำหนดแพ็กเกจ data สำหรับจัดการไฟล์ข้อมูล

import java.io.*; // นำเข้าไลบรารีสำหรับการอ่านและเขียนไฟล์
import java.util.ArrayList; // นำเข้า ArrayList เพื่อใช้เก็บข้อมูลจากไฟล์
import java.util.List; // นำเข้า List เพื่อใช้เป็นคอลเลกชันของข้อมูล

// คลาส FileManager ใช้เป็นคลาสพื้นฐานสำหรับการจัดการไฟล์
public class FileManager {
    protected String filePath; // กำหนดตัวแปรเก็บพาธไฟล์ที่ใช้ในการอ่าน/เขียนข้อมูล

    // คอนสตรักเตอร์ กำหนดพาธไฟล์ที่ต้องการจัดการ
    public FileManager(String filePath) {
        this.filePath = filePath;
    }

    // เมธอดสำหรับเขียนข้อมูลทั้งหมดลงในไฟล์ (เขียนทับข้อมูลเก่า)
    protected void writeToFile(List<String> lines) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) { // ใช้ BufferedWriter เพื่อเขียนไฟล์
            for (String line : lines) { // วนลูปเพื่อเขียนแต่ละบรรทัดลงไฟล์
                writer.write(line);
                writer.newLine(); // ขึ้นบรรทัดใหม่
            }
        }
    }

    // เมธอดสำหรับอ่านข้อมูลทั้งหมดจากไฟล์ และส่งคืนเป็น List ของ String
    protected List<String> readFromFile() throws IOException {
        List<String> lines = new ArrayList<>(); // สร้าง List สำหรับเก็บข้อมูลจากไฟล์
        File file = new File(filePath); // สร้างอ็อบเจกต์ไฟล์จากพาธที่กำหนด
        
        if (file.exists()) { // ตรวจสอบว่าไฟล์มีอยู่จริงหรือไม่
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) { // ใช้ BufferedReader เพื่ออ่านไฟล์
                String line;
                while ((line = reader.readLine()) != null) { // อ่านแต่ละบรรทัดจากไฟล์
                    lines.add(line); // เพิ่มข้อมูลลงใน List
                }
            }
        }
        return lines; // ส่งคืนข้อมูลทั้งหมดที่อ่านได้
    }

    // เมธอดสำหรับเพิ่มข้อมูล (เขียนต่อท้าย) ลงในไฟล์
    protected void appendToFile(String line) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) { // ใช้ FileWriter ในโหมด append (เขียนต่อท้าย)
            writer.write(line); // เขียนข้อมูลลงไฟล์
            writer.newLine(); // ขึ้นบรรทัดใหม่
        }
    }
}
