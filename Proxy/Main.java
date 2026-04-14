package Proxy;

// 1. Service Interface
interface ServiceInterface {
    void operation();
}

// 2. Real Service (Lớp thực thi gốc)
class Service implements ServiceInterface {
    @Override
    public void operation() {
        System.out.println("Service: Đang thực hiện xử lý nghiệp vụ thực tế.");
    }
}

// 3. Proxy (Lớp đại diện)
class Proxy implements ServiceInterface {
    private Service realService;

    public Proxy(Service s) {
        this.realService = s;
    }

    public boolean checkAccess() {
        System.out.println("Proxy: Đang kiểm tra quyền truy cập...");
        return true; // Giả sử luôn có quyền
    }

    @Override
    public void operation() {
        if (checkAccess()) {
            realService.operation();
        } else {
            System.out.println("Proxy: Truy cập bị từ chối.");
        }
    }
}

// 4. Client
public class Main {
    public static void main(String[] args) {
        Service realService = new Service();
        Proxy proxy = new Proxy(realService);

        // Client gọi thông qua Proxy
        proxy.operation();
    }
}

// Luồng hoạt động diễn ra theo các bước tương ứng với các con số trên ảnh của
// bạn:

// ServiceInterface (1): Định nghĩa một giao diện chung cho cả Service và Proxy.
// Điều này giúp Client có thể coi Proxy như một đối tượng dịch vụ thật.

// Service (2): Là đối tượng thực tế chứa logic nghiệp vụ quan trọng nhưng cần
// được bảo vệ hoặc kiểm soát.

// Proxy (3): Giữ một tham chiếu đến Service. Khi hàm operation() được gọi:

// Nó không thực hiện ngay mà gọi hàm checkAccess() để kiểm tra điều kiện.

// Nếu thỏa mãn (ví dụ: có quyền truy cập, đã đăng nhập), nó mới chuyển tiếp yêu
// cầu đến realService.operation().

// Client (4): Thay vì làm việc trực tiếp với Service, Client làm việc với
// Proxy. Client không cần biết sự khác biệt giữa đối tượng thật và đối tượng
// đại diện vì cả hai đều dùng chung một giao diện.

// Mục đích chính: Kiểm soát truy cập, trì hoãn việc khởi tạo đối tượng nặng
// (Virtual Proxy), hoặc ghi log mà không cần sửa đổi mã nguồn của lớp Service
// gốc.