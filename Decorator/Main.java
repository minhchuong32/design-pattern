package Decorator;

// --- 1. GIAO DIỆN CHUNG (COMPONENT - 1) ---
interface Component {
    void execute();
}

// --- 2. ĐỐI TƯỢNG GỐC (CONCRETE COMPONENT - 2) ---
class ConcreteComponent implements Component {
    @Override
    public void execute() {
        System.out.println("Thực hiện hành động gốc của ConcreteComponent.");
    }
}

// --- 3. LỚP TRANG TRÍ CƠ BẢN (BASE DECORATOR - 3) ---
abstract class BaseDecorator implements Component {
    protected Component wrappee; // Giữ tham chiếu đến đối tượng được bao bọc

    public BaseDecorator(Component c) {
        this.wrappee = c;
    }

    @Override
    public void execute() {
        wrappee.execute(); // Gọi hành động của đối tượng bên trong
    }
}

// --- 4. CÁC LỚP TRANG TRÍ CỤ THỂ (CONCRETE DECORATORS - 4) ---
class ConcreteDecorator1 extends BaseDecorator {
    public ConcreteDecorator1(Component c) {
        super(c);
    }

    @Override
    public void execute() {
        super.execute(); // Chạy cái cũ
        addExtraBehavior(); // Thêm cái mới
    }

    private void addExtraBehavior() {
        System.out.println("-> Đã thêm tính năng từ Decorator 1.");
    }
}

class ConcreteDecorator2 extends BaseDecorator {
    public ConcreteDecorator2(Component c) {
        super(c);
    }

    @Override
    public void execute() {
        super.execute();
        System.out.println("-> Đã thêm tính năng từ Decorator 2.");
    }
}

// --- 5. LỚP CHẠY CHƯƠNG TRÌNH (CLIENT - 5) ---
public class Main {
    public static void main(String[] args) {
        // Khởi tạo đối tượng gốc
        Component a = new ConcreteComponent();

        // Bao bọc bởi Decorator 1
        Component b = new ConcreteDecorator1(a);

        // Tiếp tục bao bọc bởi Decorator 2 (Lớp chồng lớp)
        Component c = new ConcreteDecorator2(b);

        System.out.println("Bắt đầu thực thi chuỗi hành động:");
        c.execute(); 
        // Luồng chạy: Decorator 2 -> Decorator 1 -> ConcreteComponent
    }
}


// Component (1): Là interface chung đảm bảo rằng cả đối tượng gốc và các bộ trang trí đều có phương thức execute(). Điều này giúp Client có thể coi mọi thứ đều là một Component.

// Concrete Component (2): Là đối tượng cơ bản nhất, chứa logic cốt lõi.

// Base Decorator (3): Điểm mấu chốt nằm ở đây. Nó chứa một biến wrappee kiểu Component. Điều này cho phép nó chứa bất kỳ ai thực thi interface này (có thể là đối tượng gốc hoặc một Decorator khác).

// Concrete Decorators (4): Đây là nơi "phù phép". Nó gọi hàm execute() của đối tượng bên trong (super.execute()) và sau đó thực hiện thêm các hành động riêng của nó (extra).

// Client (5): Client lắp ráp các đối tượng như lắp Lego.

// c bao bọc b, b bao bọc a.

// Khi gọi c.execute(), nó sẽ gọi vào b, b gọi vào a. Sau đó kết quả được trả ngược ra kèm theo các tính năng bổ sung của từng lớp trang trí.