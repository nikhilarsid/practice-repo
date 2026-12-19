package q39;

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
        check("OPEN:x:A READ:x:_", "A");
        check("OPEN:x:A SAY:x:B READ:x:_", "A/B");
        check("OPEN:x:A OPEN:x:B READ:x:_", "A");
        check("SAY:x:A READ:x:_", "MISSING");
        check("OPEN:x:A SAY:x:A READ:x:_", "A/A");
        check("OPEN:x:A OPEN:y:B SAY:x:C READ:y:_ READ:x:_", "B,A/C");
        System.out.println("39-SupportThread  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
