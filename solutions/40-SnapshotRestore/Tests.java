package s40;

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
        check("GET:a:_", "EMPTY");
        check("ADD:a:X SAVE:a:s ADD:a:Y LOAD:a:s GET:a:_", "X");
        check("SAVE:a:s ADD:a:Y LOAD:a:s GET:a:_", "EMPTY");
        check("ADD:a:X SAVE:a:s LOAD:b:s GET:b:_", "EMPTY");
        check("ADD:a:X LOAD:a:z GET:a:_", "X");
        check("ADD:a:X SAVE:a:s LOAD:a:s ADD:a:Y LOAD:a:s GET:a:_", "X");
        System.out.println("40-SnapshotRestore  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
