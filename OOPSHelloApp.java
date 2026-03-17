public class OOPSHelloApp {

    public static void main(String[] args) {

        // Check if user provided a name
        if (args.length > 0) {
            System.out.println("Hello " + args[0]);
        } else {
            System.out.println("Please provide your name");
        }

    }
}