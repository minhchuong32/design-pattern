package Adapter;

// 2. Client Interface: Giao diện mà Client mong muốn sử dụng
interface ClientInterface {
    void method(String data);
}

// 3. Service (Adaptee): Lớp có sẵn nhưng có giao diện không tương thích
class Service {
    public void serviceMethod(String specialData) {
        System.out.println("Service: Đang xử lý dữ liệu định dạng đặc biệt: " + specialData);
    }
}

// 4. Adapter: Lớp chuyển đổi kết nối Client và Service
class Adapter implements ClientInterface {
    private Service adaptee;

    public Adapter(Service service) {
        this.adaptee = service;
    }

    @Override
    public void method(String data) {
        System.out.println("Adapter: Đang chuyển đổi dữ liệu '" + data + "'...");
        // Logic chuyển đổi định dạng (5)
        String specialData = convertToServiceFormat(data);
        
        // Gọi phương thức của Service sau khi đã chuyển đổi
        adaptee.serviceMethod(specialData);
    }

    private String convertToServiceFormat(String data) {
        return "[Special Format] " + data;
    }
}

// 1. Client: Sử dụng ClientInterface để làm việc
public class Main {
    public static void main(String[] args) {
        // Chúng ta có một Service cũ/ngoại vi
        Service legacyService = new Service();
        
        // Nhưng Client chỉ hiểu ClientInterface, nên ta dùng Adapter
        ClientInterface adapter = new Adapter(legacyService);
        
        // Client gọi phương thức chuẩn
        adapter.method("Dữ liệu gốc");
    }
}

// Luồng hoạt động theo các số thứ tự trên sơ đồ của bạn:

// Client (1): Là lớp chứa logic nghiệp vụ. Nó muốn thực hiện một công việc nhưng định dạng dữ liệu của nó không khớp với cái mà lớp Service yêu cầu.

// Client Interface (2): Định nghĩa chuẩn giao tiếp mà Client hiểu. Client sẽ luôn gọi vào interface này để giữ cho code linh hoạt.

// Service (3): (Còn gọi là Adaptee) Là một thư viện bên thứ 3 hoặc code cũ. Nó có chức năng hữu ích nhưng phương thức của nó (serviceMethod) lại yêu cầu tham số hoặc tên hàm khác hoàn toàn.

// Adapter (4): Đây là "trái tim" của mẫu thiết kế. Nó hiện thực ClientInterface nhưng bên trong lại chứa (has-a) một đối tượng Service.

// Luồng xử lý (5): Khi Client gọi method(data) trên Adapter:

// Adapter nhận dữ liệu thông thường.

// Adapter thực hiện chuyển đổi dữ liệu đó sang định dạng "đặc biệt" mà Service yêu cầu (convertToServiceFormat).

// Cuối cùng, Adapter chuyển tiếp yêu cầu đã được xử lý cho adaptee.serviceMethod(specialData).

// Kết quả: Client có thể sử dụng được dịch vụ của Service mà không cần biết đến sự tồn tại hay cấu trúc phức tạp bên trong của nó.