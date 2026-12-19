package s52;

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
        check("2 a:0:4 b:2:1", "a,b");
        check("1 a:0:4 b:0:9 c:4:1", "a,c");
        check("2 a:5:3", "a");
        check("1 a:0:3 b:1:2", "a");
        check("3 a:1:3 b:1:1 c:2:2", "a,b,c");
        check("2", "");
        System.out.println("52-DispatchDeadline  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
