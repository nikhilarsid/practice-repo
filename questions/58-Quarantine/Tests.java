package q58;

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
        check("x:0:3 x:0:3", "3/0");
        check("a:1:3 b:1:4", "7/0");
        check("x:0:1 x:0:2 x:0:1", "0/1");
        check("x:0:1 x:0:2 x:0:3", "0/1");
        check("a:0:5 a:1:5", "10/0");
        check("a:1:7 b:1:7 a:1:8", "7/1");
        System.out.println("58-Quarantine  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
