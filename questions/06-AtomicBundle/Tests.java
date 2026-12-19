package q06;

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
        check("TAKE:A:2 END:x:0", "3/5");
        check("TAKE:B:4", "5/5");
        check("TAKE:A:6 PUT:A:3 END:x:0", "5/5");
        check("TAKE:B:5 TAKE:A:7 END:x:0", "5/5");
        check("TAKE:A:9 END:x:0 PUT:B:1 END:x:0", "5/6");
        check("PUT:B:2 END:x:0 TAKE:B:3", "5/7");
        System.out.println("06-AtomicBundle  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
