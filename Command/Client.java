package Command;

// 2. Interface Command
interface Command {
    void execute();
}

// 4. Receiver (Đối tượng nhận lệnh và thực hiện xử lý thực tế)
class Receiver {
    public void operation(String params) {
        System.out.println("Receiver thực hiện hành động với: " + params);
    }
}

// 3. ConcreteCommand (Lệnh cụ thể)
class ConcreteCommand1 implements Command {
    private Receiver receiver;
    private String params;

    public ConcreteCommand1(Receiver receiver, String params) {
        this.receiver = receiver;
        this.params = params;
    }

    @Override
    public void execute() {
        receiver.operation(params); // Chuyển tiếp yêu cầu tới Receiver
    }
}

// 1. Invoker (Đối tượng gửi yêu cầu)
class Invoker {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void executeCommand() {
        if (command != null) {
            command.execute();
        }
    }
}

// 5. Client (Khởi tạo và kết nối các thành phần)
public class Client {
    public static void main(String[] args) {
        // Tạo Receiver
        Receiver editor = new Receiver();
        
        // Tạo ConcreteCommand và gán Receiver cho nó
        Command copy = new ConcreteCommand1(editor, "Dữ liệu copy");
        
        // Tạo Invoker (ví dụ: một nút bấm)
        Invoker button = new Invoker();
        
        // Thiết lập lệnh cho Invoker
        button.setCommand(copy);
        
        // Khi người dùng tương tác, Invoker kích hoạt lệnh
        button.executeCommand();
    }
}


// Luồng hoạt động của mô hình này tách biệt bên yêu cầu và bên thực hiện:

// Khởi tạo (Client): Client tạo một đối tượng Receiver (người thực hiện thực sự) và một đối tượng ConcreteCommand. Client "đóng gói" Receiver vào trong ConcreteCommand.

// Thiết lập (Invoker): Client gán đối tượng lệnh đó cho Invoker thông qua hàm setCommand(). Lúc này, Invoker không biết lệnh đó làm gì, nó chỉ biết đó là một Command.

// Kích hoạt: Khi có sự kiện (ví dụ: click nút), Invoker gọi phương thức executeCommand(). Phương thức này sẽ gọi hàm execute() của đối tượng Command đang giữ.

// Thực thi: Bên trong hàm execute(), ConcreteCommand sẽ gọi đến phương thức tương ứng của Receiver (receiver.operation()) để hoàn tất yêu cầu.

// Lợi ích chính: Bạn có thể thay đổi hành động của một nút bấm (Invoker) chỉ bằng cách truyền cho nó một đối tượng Command khác mà không cần sửa code của lớp Invoker.