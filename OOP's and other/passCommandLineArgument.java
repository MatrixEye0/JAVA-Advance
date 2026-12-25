public class passCommandLineArgument {
    public static void main(String[] args) {
        System.out.println("Inside One");

        // Pass command-line arguments to Two
        Two.main(args);
    }
}

class Two {
    public static void main(String[] args) {
        System.out.println("Inside Two");

        if (args.length >= 2) {
            System.out.println("Argument 1: " + args[0]);
            System.out.println("Argument 2: " + args[1]);
        } else {
            System.out.println("Please provide at least two command-line arguments.");
        }
    }
}