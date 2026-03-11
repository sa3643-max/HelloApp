public class HelloWorld {

    public static void main(String[] args) {

        // Check if user provided a command-line argument
        if (args.length > 0) {
            String name = args[0];
            System.out.println("Hello" + name);
        } else {
            System.out.println("Please provide your name as a command-line argument.");
        }

    }
}