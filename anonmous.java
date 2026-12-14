interface Greeting {
    void sayHello();
}

public class anonmous {
    public static void main(String[] args) {
        // Declaring and instantiating an anonymous class
        Greeting englishGreeting = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello!");
            }
        };

        englishGreeting.sayHello(); // Output: Hello!
    }
}
