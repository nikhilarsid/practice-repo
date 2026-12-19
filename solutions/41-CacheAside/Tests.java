package s41;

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
        check("GET:x:_", "MISS/1");
        check("GET:x:_ GET:x:_", "MISS,MISS/1");
        check("PUT:x:A GET:x:_ PUT:x:B GET:x:_", "A,B/2");
        check("PUT:x:A GET:x:_ DEL:x:_ GET:x:_", "A,MISS/2");
        check("GET:x:_ PUT:x:A GET:x:_", "MISS,A/2");
        check("PUT:a:X GET:a:_ PUT:b:Y GET:a:_", "X,X/1");
        System.out.println("41-CacheAside  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
