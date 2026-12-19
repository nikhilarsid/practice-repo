package s57;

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
        check("a:10:1 a:5:3", "4");
        check("x:10:5 x:6:2 x:4:7", "7");
        check("a:30:2 b:1:4", "6");
        check("a:0:1000000000 a:1:1000000000 a:2:1000000000", "3000000000");
        check("a:6:1 a:0:2", "1");
        check("x:8:-4 x:8:2", "-2");
        System.out.println("57-LateArrival  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
