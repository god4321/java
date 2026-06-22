class Animal {
    public String sound() { return "..."; }
    public void speak() {
        System.out.println("Animal says: " + sound());
    }
}

class Dog extends Animal {
    @Override
    public String sound() { return "Woof"; }
}

class Cat extends Animal {
    @Override
    public String sound() { return "Meow"; }
}

public class Main {
    public static void main(String[] args) {
        Animal a = new Dog();
        Animal b = new Cat();
        a.speak();
        b.speak();
    }
}