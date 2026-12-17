

public class Sum {

    public static int sum(int a, int b) {
        return a + b;
    }
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Please provide two numbers as command line arguments.");
            System.exit(1);
        }
        int input1 = Integer.parseInt(args[0]);
        int input2 = Integer.parseInt(args[1]);

        System.out.println(sum(input1, input2));
    }
}