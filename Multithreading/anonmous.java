interface Greeting {
    void sayHello();
}

public class anonmous {
    public static void main(String[] args) {
        // Declaring and instantiating an anonymous class
        Greeting englishGreeting = new Greeting() {
            public void sayHello() {
                System.out.println("kya hal hai");
            }
        };

        englishGreeting.sayHello(); 
    }
}
