package Singleton;

class Singleton {

    // (1) biến static lưu instance duy nhất
    private static Singleton instance;

    // (2) constructor private (không cho new từ ngoài)
    private Singleton() {
        System.out.println("Singleton created");
    }

    // (3) method lấy instance
    public static Singleton getInstance() {
        if (instance == null) {
            // nếu chưa có thì tạo mới
            instance = new Singleton();
        }
        return instance;
    }
}

public class Main {
    public static void main(String[] args) {

        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        System.out.println(s1 == s2); // true (cùng 1 object)
    }
}

// Client gọi

// Singleton.getInstance();

// Kiểm tra instance

// if (instance == null)

// Nếu chưa có → tạo mới

// instance = new Singleton();
// Nếu đã có → dùng lại
// 👉 Luôn trả về cùng 1 object: Singleton đảm bảo chỉ có 1 instance duy nhất và
// truy cập toàn cục