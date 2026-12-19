package s32;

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
        check("x:1", "x:1");
        check("A:1&a:2", "a:2");
        check("T:12:45", "t:12:45");
        check("b:&a:2", "a:2&b:");
        check(":x&oops", "");
        check("B:v:z&b:&A:2", "a:2&b:");
        System.out.println("32-QueryMerge  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
