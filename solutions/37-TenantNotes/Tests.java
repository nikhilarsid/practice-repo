package s37;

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
        check("PUT:a/x:ok GET:a/x:_", "ok");
        check("PUT:a/x:A GET:b/x:_", "MISSING");
        check("PUT:a/x:X DEL:a/x:_ GET:a/x:_", "MISSING");
        check("PUT:a/x:A PUT:b/x:B GET:a/x:_ GET:b/x:_", "A,B");
        check("GET:a/z:_", "MISSING");
        check("PUT:a/x:A DEL:b/x:_ GET:a/x:_", "A");
        System.out.println("37-TenantNotes  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
