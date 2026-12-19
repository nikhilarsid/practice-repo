package s01;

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
        check("H:a:2", "3/1");
        check("H:a:5", "0/1");
        check("H:a:2 R:a:0", "5/0");
        check("H:a:3 H:b:3", "2/1");
        check("H:a:2 H:a:1 R:a:0 R:a:0", "5/0");
        check("H:a:0 H:b:5 R:b:0 H:b:4", "1/1");
        System.out.println("01-StockHold  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
