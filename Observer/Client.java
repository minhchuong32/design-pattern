package Observer;

import java.util.ArrayList;
import java.util.List;

// 3. Subscriber Interface
interface Subscriber {
    void update(String context);
}

// 1. Publisher (Đối tượng phát tin)
class Publisher {
    private List<Subscriber> subscribers = new ArrayList<>();
    private String mainState;

    // Quản lý danh sách người đăng ký
    public void subscribe(Subscriber s) {
        subscribers.add(s);
    }

    public void unsubscribe(Subscriber s) {
        subscribers.remove(s);
    }

    // 2. Thông báo cho tất cả subscriber
    public void notifySubscribers() {
        for (Subscriber s : subscribers) {
            s.update(mainState);
        }
    }

    // Logic chính của ứng dụng
    public void mainBusinessLogic(String newState) {
        this.mainState = newState;
        System.out.println("Publisher: Trạng thái đã thay đổi thành: " + newState);
        notifySubscribers();
    }
}

// 4 & 5. Concrete Subscribers (Các lớp nhận tin cụ thể)
class ConcreteSubscriberA implements Subscriber {
    @Override
    public void update(String context) {
        System.out.println("Subscriber A nhận thông báo: " + context);
    }
}

class ConcreteSubscriberB implements Subscriber {
    @Override
    public void update(String context) {
        System.out.println("Subscriber B nhận thông báo: " + context);
    }
}

// 6. Client (Chạy chương trình)
public class Client {
    public static void main(String[] args) {
        Publisher store = new Publisher();

        // Đăng ký người nhận
        Subscriber sub1 = new ConcreteSubscriberA();
        Subscriber sub2 = new ConcreteSubscriberB();

        store.subscribe(sub1);
        store.subscribe(sub2);

        // Thay đổi trạng thái -> Tự động thông báo
        store.mainBusinessLogic("Sản phẩm mới đã về!");
        
        // Hủy đăng ký một người và cập nhật tiếp
        store.unsubscribe(sub1);
        store.mainBusinessLogic("Giảm giá 50%!");
    }
}






// Mẫu này hoạt động dựa trên cơ chế "Đăng ký - Phát tin":

// Đăng ký (Subscribe): Các đối tượng ConcreteSubscriber chủ động đăng ký thông tin của mình vào danh sách nội bộ của Publisher.

// Thay đổi trạng thái: Khi Publisher thực hiện một hành động quan trọng (trong hàm mainBusinessLogic), nó sẽ cập nhật trạng thái mới cho chính mình.

// Thông báo (Notify): Sau khi trạng thái thay đổi, Publisher sẽ tự động duyệt qua danh sách tất cả các subscribers và gọi hàm update() của từng đối tượng đó.

// Cập nhật (Update): Từng Subscriber sẽ nhận được dữ liệu (context) từ Publisher và tự thực hiện logic riêng của nó (ví dụ: hiển thị thông báo, gửi email, cập nhật log).

// Điểm mạnh: Publisher hoàn toàn không cần biết lớp cụ thể của Subscriber là gì, nó chỉ cần biết lớp đó có hàm update(). Điều này giúp hệ thống cực kỳ linh hoạt (Loose Coupling).