package Builder;
// --- 1. ĐỊNH NGHĨA CÁC SẢN PHẨM (PRODUCTS) ---
class Product1 {
    private String partA;
    private String partB;

    public void setPartA(String a) { this.partA = a; }
    public void setPartB(String b) { this.partB = b; }

    public void show() {
        System.out.println("Sản phẩm 1 hoàn thiện với: " + partA + ", " + partB);
    }
}

class Product2 {
    private String feature;

    public void setFeature(String f) { this.feature = f; }

    public void display() {
        System.out.println("Sản phẩm 2 có tính năng: " + feature);
    }
}

// --- 2. INTERFACE BUILDER (Giao diện chung) ---
interface Builder {
    void reset();
    void buildStepA();
    void buildStepB();
    void buildStepZ();
}

// --- 3. CÁC LỚP BUILDER CỤ THỂ (CONCRETE BUILDERS) ---
class ConcreteBuilder1 implements Builder {
    private Product1 result;

    @Override
    public void reset() { this.result = new Product1(); }

    @Override
    public void buildStepA() { result.setPartA("Cánh tay robot"); }

    @Override
    public void buildStepB() { result.setPartB("Cảm biến hồng ngoại"); }

    @Override
    public void buildStepZ() { /* Không dùng bước này cho Product1 */ }

    public Product1 getResult() { return this.result; }
}

class ConcreteBuilder2 implements Builder {
    private Product2 result;

    @Override
    public void reset() { this.result = new Product2(); }

    @Override
    public void buildStepA() { /* Không dùng bước này */ }

    @Override
    public void buildStepB() { result.setFeature("Kết nối Bluetooth siêu tốc"); }

    @Override
    public void buildStepZ() { /* Logic khác */ }

    public Product2 getResult() { return this.result; }
}

// --- 4. LỚP ĐIỀU PHỐI (DIRECTOR) ---
class Director {
    private Builder builder;

    public Director(Builder builder) {
        this.builder = builder;
    }

    public void changeBuilder(Builder builder) {
        this.builder = builder;
    }

    // Quy trình xây dựng kiểu "đầy đủ"
    public void constructFull(String type) {
        builder.reset();
        if (type.equals("simple")) {
            builder.buildStepA();
        } else {
            builder.buildStepB();
            // builder.buildStepZ(); 
        }
    }
}

// --- 5. LỚP CHÍNH ĐỂ CHẠY (CLIENT) ---
public class BuilderPatternDemo {
    public static void main(String[] args) {
        // Khởi tạo Builder cho Sản phẩm 1
        ConcreteBuilder1 b1 = new ConcreteBuilder1();
        Director director = new Director(b1);

        // Director ra lệnh xây dựng
        System.out.println("--- Đang tạo Product 1 ---");
        director.constructFull("simple");
        Product1 p1 = b1.getResult();
        p1.show();

        // Đổi sang Builder cho Sản phẩm 2
        ConcreteBuilder2 b2 = new ConcreteBuilder2();
        director.changeBuilder(b2);

        System.out.println("\n--- Đang tạo Product 2 ---");
        director.constructFull("full"); // Chạy logic khác trong director
        Product2 p2 = b2.getResult();
        p2.display();
    }
}

// Builder Interface: Đóng vai trò như một "bản hợp đồng", bắt buộc mọi công nhân (Concrete Builder) phải có các kỹ năng (method) giống nhau.

// Concrete Builder: Là người trực tiếp lắp ráp sản phẩm. Mỗi ông thợ giữ một cái máy (Product) riêng và lắp linh kiện vào đó.

// Director: Là người quản lý. Ông này không biết lắp ráp, ông chỉ biết "Thứ tự": Làm bước A trước, rồi đến bước B.

// Client (Main): Là khách hàng. Bạn chọn thợ (Builder), đưa thợ cho quản lý (Director) và cuối cùng nhận lại món đồ hoàn chỉnh từ tay người thợ đó.