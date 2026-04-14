package State;
// 2. Interface State
interface State {
    void setContext(Context context);
    void doThis();
    void doThat();
}

// 1. Context (Lớp có hành vi thay đổi theo trạng thái)
class Context {
    private State state;

    public Context(State initialState) {
        this.changeState(initialState);
    }

    public void changeState(State state) {
        this.state = state;
        this.state.setContext(this); // Gán context cho state để state có thể chuyển đổi ngược lại
    }

    public void doThis() {
        state.doThis();
    }

    public void doThat() {
        state.doThat();
    }
}

// 3 & 4. Concrete States (Các trạng thái cụ thể)
class ConcreteStateA implements State {
    private Context context;

    @Override
    public void setContext(Context context) {
        this.context = context;
    }

    @Override
    public void doThis() {
        System.out.println("State A: Đang thực hiện doThis. Chuyển sang State B...");
        context.changeState(new ConcreteStateB()); // 4. Tự chuyển đổi trạng thái
    }

    @Override
    public void doThat() {
        System.out.println("State A: Thực hiện doThat.");
    }
}

class ConcreteStateB implements State {
    private Context context;

    @Override
    public void setContext(Context context) {
        this.context = context;
    }

    @Override
    public void doThis() {
        System.out.println("State B: Thực hiện doThis.");
    }

    @Override
    public void doThat() {
        System.out.println("State B: Đang thực hiện doThat. Quay lại State A...");
        context.changeState(new ConcreteStateA());
    }
}

// Client
public class Main {
    public static void main(String[] args) {
        // Khởi tạo trạng thái ban đầu
        State initialState = new ConcreteStateA();
        Context context = new Context(initialState);

        // Client gọi hành động, hành vi sẽ khác nhau tùy vào trạng thái hiện tại
        context.doThis(); // Sẽ thực hiện logic A và chuyển sang B
        context.doThis(); // Bây giờ đang là B, sẽ thực hiện logic B
        context.doThat(); // Thực hiện logic B và chuyển về A
    }
}


// Mẫu này hoạt động dựa trên nguyên tắc ủy quyền (delegation):

// Context là đại diện: Client không làm việc trực tiếp với các lớp trạng thái. Client chỉ gọi các phương thức trên Context.

// Ủy quyền hành động: Khi một phương thức được gọi (ví dụ doThis()), Context sẽ không tự xử lý mà gọi ngay state.doThis(). Đối tượng state hiện tại là gì thì hành vi tương ứng đó sẽ được thực thi.

// Tự chuyển đổi trạng thái (Transition): Đây là điểm hay nhất. Các lớp ConcreteState giữ một tham chiếu đến Context. Khi một hành động xảy ra đạt đủ điều kiện, chính đối tượng trạng thái đó sẽ gọi context.changeState() để thay thế chính nó bằng một trạng thái mới.

// Kết quả: Đối tượng Context trông như thể "biến hình" sau mỗi thao tác, giúp loại bỏ các câu lệnh if-else hoặc switch-case phức tạp và cồng kềnh thường thấy khi quản lý trạng thái.