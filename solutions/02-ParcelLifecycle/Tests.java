package s02;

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
        check("NEW:a:0", "NEW");
        check("PACK:x:0", "NONE");
        check("NEW:x:0 PACK:x:0 SHIP:x:0 CANCEL:x:0", "SHIP");
        check("NEW:x:0 CANCEL:x:0 NEW:x:0", "CANCEL");
        check("NEW:z:0 PACK:z:0 NEW:y:0 SHIP:z:0 DONE:z:0", "DONE");
        check("NEW:x:0 PACK:x:0 CANCEL:x:0", "CANCEL");
        System.out.println("02-ParcelLifecycle  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
