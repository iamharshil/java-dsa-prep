
public class IsEven {
    public static String isEven(int number) {
        if (number % 2 == 0) {
            return "Even";
        } else {
            return "Odd";
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Please provide only 1 argument");
            System.exit(1);
        }

        int n1 = Integer.parseInt(args[0]);

        System.out.println(isEven(n1));
    }
}
