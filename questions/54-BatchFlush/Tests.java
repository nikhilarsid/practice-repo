package q54;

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
        check("5 a:0:2 b:1:3", "a+b");
        check("4 a:0:3 b:0:2 c:1:1", "a,b+c");
        check("2 a:0:5 b:0:1", "a,b");
        check("5 a:0:1", "a");
        check("3 a:0:2 b:1:1 c:1:2 d:2:1", "a+b,c+d");
        check("2", "");
        System.out.println("54-BatchFlush  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
