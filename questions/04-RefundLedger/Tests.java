package q04;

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
        check("PAY:a:8", "8/0");
        check("PAY:a:8 REF:a:3", "5/1");
        check("PAY:a:8 REF:a:8 PAY:a:4", "0/1");
        check("REF:b:4 PAY:a:5 REF:b:1", "5/0");
        check("PAY:a:9 REF:a:4 REF:a:6", "5/1");
        check("PAY:x:6 REF:x:2 PAY:x:8 REF:x:4", "0/2");
        System.out.println("04-RefundLedger  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
