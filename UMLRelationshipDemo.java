// --- 1. Implementation & Inheritance ---
interface Flyable {
    void fly();
}

class Animal {
    void eat() { System.out.println("Eating..."); }
}

// Bird vừa Kế thừa (Inheritance) vừa Triển khai Interface (Implementation)
class Bird extends Animal implements Flyable {
    @Override
    public void fly() { System.out.println("Bird is flying"); }
}

// --- 2. Các lớp hỗ trợ cho Association/Aggregation/Composition ---
class Engine {
    void start() { System.out.println("Engine started"); }
}

class Wheel {
    void rotate() { System.out.println("Wheel rotating"); }
}

class Driver {
    String name = "Gosu";
}

// --- 3. Lớp chính minh họa các mối quan hệ ---
class Car {
    // A. COMPOSITION: Car "có" Engine. Engine được tạo cùng lúc với Car.
    // Nếu Car bị hủy, Engine này cũng mất đi.
    private final Engine engine = new Engine();

    // B. AGGREGATION: Car "có" Wheel. 
    // Wheel được truyền từ ngoài vào, nó có thể tồn tại độc lập với Car: 2 obj toàn thể-bộ phận với nhau.
    private Wheel wheel;
    public void setWheel(Wheel wheel) {
        this.wheel = wheel;
    }

//     B2: 
//     class Library {
//     private List<Book> books; // Library "chứa" các Book

//     // Book được tạo ở đâu đó bên ngoài rồi mới đưa vào Library
//     public Library(List<Book> books) {
//         this.books = books;
//     }
    
//     // Nếu Library bị xóa (object = null), list 'books' truyền từ ngoài vào vẫn tồn tại.
// }


    // C. ASSOCIATION: Car liên kết với Driver(tài xế): 2 obj quen biết/ tương tác
    private Driver driver; // field (instance variable)
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // D. DEPENDENCY: Car phụ thuộc vào Fuel (Xăng) trong một phương thức.
    // Fuel chỉ xuất hiện như một tham số, không phải là thuộc tính của Car.
    public void refuel(Fuel fuel) {
        System.out.println("Refueling with " + fuel.type);
    }

    // D2:
    // class Printer {
    // // Dependency: Printer phụ thuộc vào Document trong phương thức print
    // void print(Document doc) {
    //     System.out.println("Đang in: " + doc.content);
    // }
    // }
}

class Fuel {
    String type = "Petrol";
}

// --- Class Test ---
public class UMLRelationshipDemo {
    public static void main(String[] args) {
        // Khởi tạo các đối tượng độc lập
        Wheel myWheel = new Wheel();
        Driver myDriver = new Driver();
        Fuel myFuel = new Fuel();

        // Tạo Car
        Car myCar = new Car();
        
        myCar.setWheel(myWheel);   // Aggregation
        myCar.setDriver(myDriver); // Association
        myCar.refuel(myFuel);      // Dependency
        
        System.out.println("Mọi mối quan hệ đã được thiết lập!");
    }
}
// Mối quan hệ,Code Java tương ứng,Mức độ gắn kết
// Dependency,Xuất hiện trong tham số hàm hoặc biến local,Rất thấp
// Association,Là một thuộc tính (field),Thấp
// Aggregation,"Là thuộc tính, gán qua Constructor hoặc Setter",Trung bình
// Composition,"Là thuộc tính, khởi tạo ngay bên trong Class",Cao
// Implementation,implements Interface,Chặt chẽ (Hợp đồng)
// Inheritance,extends Class,Rất chặt chẽ (Cha-Con)
