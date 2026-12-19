package s38;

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
        check("GET:a:_", "0");
        check("SET:a:0 SET:a:1 GET:a:_", "OK,OK,2");
        check("SET:x:2 GET:x:_", "STALE,0");
        check("SET:x:0 SET:x:0 GET:x:_", "OK,STALE,1");
        check("SET:a:0 SET:b:1", "OK,STALE");
        check("SET:a:0 SET:a:0 SET:a:1", "OK,STALE,OK");
        System.out.println("38-VersionGuard  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
