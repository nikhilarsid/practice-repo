package q50;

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
        check("1 x:0:2", "x");
        check("2 b:0:4 a:0:1", "a,b");
        check("3 x:0:2 z:1:5 a:2:1", "x,a,z");
        check("2 b:1:2 a:1:2", "a,b");
        check("3 a:4:5 b:5:1 c:6:1", "a,b,c");
        check("2", "");
        System.out.println("50-ShortestJob  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
