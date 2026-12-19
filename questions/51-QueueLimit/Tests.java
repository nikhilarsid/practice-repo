package q51;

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
        check("1 a:0:3 b:1:1", "b");
        check("1 a:0:3 b:3:2", "");
        check("2 a:0:4 b:1:2 c:5:1 d:5:1", "d");
        check("2 a:0:3 b:0:3 c:0:1", "c");
        check("1 a:0:2 b:2:1 c:3:1", "");
        check("3", "");
        System.out.println("51-QueueLimit  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
