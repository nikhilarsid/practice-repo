package q60;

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
        check("a:0:5", "a:5");
        check("a:1:-2 a:0:5", "a:3");
        check("a:0:3 a:0:8", "a:3");
        check("a:0:3 a:1:-5", "a:3");
        check("b:1:-4 a:1:2 b:2:5", "a:2,b:5");
        check("x:0:1000000000 x:1:1000000000 x:2:1000000000", "x:3000000000");
        System.out.println("60-RebuildBalances  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
