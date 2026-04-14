package Strategy;

// 2. Interface Strategy
interface Strategy {
    void execute(String data);
}

// 3. Concrete Strategies (Các thuật toán cụ thể)
class ConcreteStrategyA implements Strategy {
    @Override
    public void execute(String data) {
        System.out.println("Sử dụng chiến lược A để xử lý: " + data);
    }
}

class ConcreteStrategyB implements Strategy {
    @Override
    public void execute(String data) {
        System.out.println("Sử dụng chiến lược B để xử lý: " + data);
    }
}

// 1. Context (Lớp sử dụng chiến lược)
class Context {
    private Strategy strategy;

    // Cho phép thay đổi chiến lược linh hoạt
    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public void doSomething(String data) {
        if (strategy != null) {
            strategy.execute(data); // Ủy quyền cho strategy thực hiện
        } else {
            System.out.println("Chưa thiết lập chiến lược!");
        }
    }
}

// 5. Client
public class Main {
    public static void main(String[] args) {
        Context context = new Context();
        String data = "Dữ liệu quan trọng";

        // 4. Client chọn chiến lược A
        Strategy strA = new ConcreteStrategyA();
        context.setStrategy(strA);
        context.doSomething(data);

        // Client đổi sang chiến lược B tại thời điểm runtime (đang chạy)
        Strategy strB = new ConcreteStrategyB();
        context.setStrategy(strB);
        context.doSomething(data);
    }
}

// Mẫu Strategy hoạt động dựa trên nguyên lý thành phần (composition) thay vì
// thừa kế:

// Tính đa hình: Strategy là một interface chung. Các thuật toán cụ thể
// (ConcreteStrategyA, B) cài đặt interface này với những cách xử lý khác nhau.

// Ủy quyền (Delegation): Lớp Context không trực tiếp thực hiện thuật toán. Nó
// giữ một tham chiếu đến đối tượng Strategy và khi cần, nó chỉ việc gọi
// strategy.execute().

// Linh hoạt tối đa: Điểm khác biệt lớn nhất so với các mẫu khác là Client hoàn
// toàn kiểm soát. Client quyết định chiến lược nào được sử dụng và có thể hoán
// đổi chúng ngay lập tức mà không làm ảnh hưởng đến mã nguồn của lớp Context.