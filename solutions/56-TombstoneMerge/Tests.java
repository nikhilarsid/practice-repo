package s56;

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
        check("x:2:3", "x:3");
        check("x:3:-1 x:2:7", "");
        check("b:2:5 a:4:8 b:2:7", "a:8,b:7");
        check("a:1:5 a:2:-1", "");
        check("x:3:8 x:1:-1", "x:8");
        check("a:1:-1 a:1:4", "a:4");
        System.out.println("56-TombstoneMerge  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
