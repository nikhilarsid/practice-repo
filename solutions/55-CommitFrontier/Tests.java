package s55;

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
        check("a:0:1", "1");
        check("a:2:0 a:1:0 a:0:0", "0,0,3");
        check("a:0:0 b:1:0", "1,0");
        check("a:0:0 a:0:1", "1,1");
        check("a:1:0 b:0:0 a:0:0", "0,1,2");
        check("a:3:0 a:0:0 a:2:0 a:1:0", "0,1,1,4");
        System.out.println("55-CommitFrontier  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
