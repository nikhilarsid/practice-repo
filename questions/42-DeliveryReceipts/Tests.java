package q42;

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
        check("SEND:a:X SEND:a:X", "1/0");
        check("SEND:a:X ACK:a:X", "0/1");
        check("ACK:a:X SEND:a:X", "1/0");
        check("SEND:a:X ACK:a:X SEND:a:X", "0/1");
        check("SEND:a:X SEND:b:X ACK:a:X", "1/1");
        check("ACK:x:A ACK:x:A", "0/0");
        System.out.println("42-DeliveryReceipts  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
