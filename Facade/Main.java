package Facade;

import java.util.ArrayList;
import java.util.List;

// --- 3. SUBSYSTEM CLASSES ---
// Các lớp phức tạp bên trong hệ thống mà Client không nên phải thao tác trực tiếp
class SubsystemClassA {
    public void operationA() {
        System.out.println("Subsystem A: Đang khởi tạo...");
    }
}

class SubsystemClassB {
    public void operationB() {
        System.out.println("Subsystem B: Đang xử lý dữ liệu phức tạp...");
    }
}

class SubsystemClassC {
    public void operationC() {
        System.out.println("Subsystem C: Hoàn tất tác vụ.");
    }
}

// --- 2. ADDITIONAL FACADE ---
// Một Facade bổ sung để tách biệt các nhóm chức năng khác nhau nếu cần
class AdditionalFacade {
    public void anotherOperation() {
        System.out.println("Additional Facade: Thực hiện các tác vụ phụ trợ...");
    }
}

// --- 1. FACADE ---
// Lớp chính cung cấp giao diện đơn giản cho các subsystem phức tạp
class Facade {
    // - linksToSubsystemObjects
    private SubsystemClassA subA;
    private SubsystemClassB subB;
    private SubsystemClassC subC;
    
    // - optionalAdditionalFacade
    private AdditionalFacade optionalAdditionalFacade;

    public Facade() {
        this.subA = new SubsystemClassA();
        this.subB = new SubsystemClassB();
        this.subC = new SubsystemClassC();
        this.optionalAdditionalFacade = new AdditionalFacade();
    }

    // + subsystemOperation()
    public void subsystemOperation() {
        System.out.println("Facade: Bắt đầu điều phối hệ thống...");
        subA.operationA();
        subB.operationB();
        
        // Gọi đến Additional Facade nếu cần
        optionalAdditionalFacade.anotherOperation();
        
        subC.operationC();
        System.out.println("Facade: Mọi thứ đã sẵn sàng!");
    }
}

// --- 4. CLIENT ---
// Client chỉ làm việc với Facade, không cần biết bên trong có bao nhiêu subsystem
class Client {
    public void run() {
        Facade facade = new Facade();
        // Client gọi một phương thức đơn giản thay vì phải gọi hàng loạt lớp subsystem
        facade.subsystemOperation();
    }
}

// --- MAIN CLASS ĐỂ CHẠY THỬ ---
public class Main {
    public static void main(String[] args) {
        Client client = new Client();
        client.run();
    }
}