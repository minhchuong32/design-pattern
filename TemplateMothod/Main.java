package TemplateMothod;
// 1. Abstract Class: Định nghĩa khung thuật toán
abstract class AbstractClass {
    
    // Phương thức Template định nghĩa khung (xương sống) của thuật toán
    public final void templateMethod() {
        step1();
        if (step2()) {
            step3();
        } else {
            step4();
        }
    }

    // Các bước có thể có mặc định hoặc bắt buộc ghi đè
    protected void step1() {
        System.out.println("AbstractClass: Đang thực hiện step 1 (Mặc định)");
    }

    // step2 đóng vai trò như một "Hook" để điều hướng thuật toán
    protected abstract boolean step2();

    protected abstract void step3();

    protected abstract void step4();
}

// 2. Concrete Class 1: Chỉ ghi đè các bước cần thiết
class ConcreteClass1 extends AbstractClass {
    @Override
    protected boolean step2() {
        return true; // Điều kiện để chạy step 3
    }

    @Override
    protected void step3() {
        System.out.println("ConcreteClass1: Thực hiện step 3");
    }

    @Override
    protected void step4() {
        // Không dùng tới trong luồng của Class 1 nhưng vẫn phải override nếu là abstract
    }
}

// 2. Concrete Class 2: Ghi đè toàn bộ các bước
class ConcreteClass2 extends AbstractClass {
    @Override
    protected void step1() {
        System.out.println("ConcreteClass2: Ghi đè lại step 1");
    }

    @Override
    protected boolean step2() {
        return false; // Điều kiện để chạy step 4
    }

    @Override
    protected void step3() { }

    @Override
    protected void step4() {
        System.out.println("ConcreteClass2: Thực hiện step 4");
    }
}

// Client code
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Chạy ConcreteClass 1 ---");
        AbstractClass c1 = new ConcreteClass1();
        c1.templateMethod();

        System.out.println("\n--- Chạy ConcreteClass 2 ---");
        AbstractClass c2 = new ConcreteClass2();
        c2.templateMethod();
    }
}

// Luồng hoạt động tuân thủ chặt chẽ theo ghi chú logic trong ảnh của bạn:

// AbstractClass (1): Đóng vai trò là "nhà thiết kế". Nó giữ phương thức templateMethod(). Phương thức này được đánh dấu là final (trong thực tế) để đảm bảo các lớp con không thể phá vỡ thứ tự các bước: step1 -> check step2 -> step3/step4.

// Các bước (Steps): * Có thể là abstract (bắt buộc lớp con triển khai như step3, step4).

// Có thể là concrete (đã có sẵn code mặc định như step1).

// Có thể là hook (phương thức trả về boolean để quyết định hướng đi của thuật toán như step2).

// ConcreteClasses (2): Các lớp này không thay đổi cấu trúc của templateMethod() mà chỉ "điền vào chỗ trống" bằng cách cung cấp chi tiết cụ thể cho từng bước.

// ConcreteClass1 chọn đi theo hướng step3.

// ConcreteClass2 chọn đi theo hướng step4 và thay đổi luôn cả step1.

// Lợi ích: Tái sử dụng code tối đa ở lớp cha và chỉ yêu cầu lớp con tập trung vào logic khác biệt.