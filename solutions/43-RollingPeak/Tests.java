package s43;

public class Tests {
    private static int passed, attempted;

    private static void check(String request, String expected) {
        attempted++;
        try {
            String actual = Service.run(request);
            if (expected.equals(actual)) {
                passed++;
                return;
            }
            System.out.printf("FAIL [%s] expected <%s> got <%s>%n", request, expected, actual);
        } catch (RuntimeException ex) {
            System.out.println("ERROR [" + request + "] " + ex);
            ex.printStackTrace(System.out);
        }
    }

    public static void main(String[] args) {
        check("1 2 1", "2,1");
        check("3 1 3 2", "3");
        check("2 5 1 2", "5,2");
        check("2 -2 -3 -4", "-2,-3");
        check("2 3 3 4", "3,4");
        check("3 1 5 3 2 0", "5,5,3");
        System.out.println("43-RollingPeak  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
