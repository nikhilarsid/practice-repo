package s59;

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
        check("a:0:1", "");
        check("a:2:1", "0-1");
        check("x:0:1 x:2:3", "1-1");
        check("x:2:7 x:1:0 x:0:0", "");
        check("a:1:1 a:1:3 a:5:0", "0-0,2-4");
        check("x:4:1 x:0:1 x:3:2", "1-2");
        System.out.println("59-MissingRanges  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
