package AbstractFactory;

// --- 1. ABSTRACT PRODUCTS ---
// Định nghĩa giao diện cho các loại sản phẩm khác nhau
interface AbstractProductA {
    void doSomethingA();
}

interface AbstractProductB {
    void doSomethingB();
}

// --- 2. CONCRETE PRODUCTS ---
// Các biến thể của Sản phẩm A
class ConcreteProductA1 implements AbstractProductA {
    public void doSomethingA() {
        System.out.println("Sử dụng: ConcreteProductA1");
    }
}

class ConcreteProductA2 implements AbstractProductA {
    public void doSomethingA() {
        System.out.println("Sử dụng: ConcreteProductA2");
    }
}

// Các biến thể của Sản phẩm B
class ConcreteProductB1 implements AbstractProductB {
    public void doSomethingB() {
        System.out.println("Sử dụng: ConcreteProductB1");
    }
}

class ConcreteProductB2 implements AbstractProductB {
    public void doSomethingB() {
        System.out.println("Sử dụng: ConcreteProductB2");
    }
}

// --- 3. ABSTRACT FACTORY ---
// Giao diện Factory khai báo các phương thức tạo sản phẩm trừu tượng
interface AbstractFactory {
    AbstractProductA createProductA();

    AbstractProductB createProductB();
}

// --- 4. CONCRETE FACTORIES ---
// Factory 1 tạo ra các sản phẩm thuộc họ số 1 (A1, B1)
class ConcreteFactory1 implements AbstractFactory {
    @Override
    public AbstractProductA createProductA() {
        return new ConcreteProductA1();
    }

    @Override
    public AbstractProductB createProductB() {
        return new ConcreteProductB1();
    }
}

// Factory 2 tạo ra các sản phẩm thuộc họ số 2 (A2, B2)
class ConcreteFactory2 implements AbstractFactory {
    @Override
    public AbstractProductA createProductA() {
        // Ghi chú trong ảnh: return new ConcreteProductA2()
        return new ConcreteProductA2();
    }

    @Override
    public AbstractProductB createProductB() {
        return new ConcreteProductB2();
    }
}

// --- 5. CLIENT ---
// Client sử dụng Factory và Product thông qua interface trừu tượng
class Client {
    private AbstractFactory factory;

    public Client(AbstractFactory f) {
        this.factory = f;
    }

    public void someOperation() {
        // Ghi chú trong ảnh: ProductA pa = factory.createProductA()
        AbstractProductA pa = factory.createProductA();
        AbstractProductB pb = factory.createProductB();

        pa.doSomethingA();
        pb.doSomethingB();
    }
}

// --- MAIN CLASS ĐỂ CHẠY THỬ ---
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Client sử dụng Factory 1 ---");
        Client client1 = new Client(new ConcreteFactory1());
        client1.someOperation();

        System.out.println("\n--- Client sử dụng Factory 2 ---");
        Client client2 = new Client(new ConcreteFactory2());
        client2.someOperation();
    }
}