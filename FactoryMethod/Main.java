package FactoryMethod;

interface Product {
    public void doStuff();
}

class ConcreteProA implements Product {
    @Override
    public void doStuff() {
        System.out.println("do st a");
    }
}


class ConcreteProB implements Product {
    @Override
    public void doStuff() {
        System.out.println("do st b");
    }
}


abstract class Creator {
    abstract Product createProduct();

    void someOperation() {
        Product p = createProduct();
        p.doStuff();
    }
}

class ConcreteCreatorA extends Creator {
    
    @Override 
    Product createProduct() {
        return new ConcreteProA();
    }
}

class ConcreteCreatorB extends Creator {
    
    @Override 
    Product createProduct() {
        return new ConcreteProB();
    }
}


public class Main {
    public static void main(String[] args) {
        Creator creator;

        // Client chọn Creator cụ thể
        creator = new ConcreteCreatorA();
        // Gọi business method
        // Bên trong someOperation(): goi factory method Product p = createProduct();
        creator.someOperation(); // tạo ProductA

        creator = new ConcreteCreatorB();
        creator.someOperation(); // tạo ProductB
    }
}