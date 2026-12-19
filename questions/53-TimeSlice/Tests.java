package q53;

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
        check("2 a:0:1", "a");
        check("2 a:0:4 b:0:1", "b,a");
        check("2 a:0:2 b:0:1", "a,b");
        check("1 a:0:3 b:0:2 c:0:1", "c,b,a");
        check("3 a:0:6 b:0:4", "a,b");
        check("1", "");
        System.out.println("53-TimeSlice  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
