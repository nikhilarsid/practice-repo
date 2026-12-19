package s24;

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
        check("3 a:0", "1/a");
        check("1 a:0 a:0", "1/a");
        check("2 a:1 b:2 a:3 c:4", "3/a,c");
        check("3 x:1 y:1 x:1", "2/y,x");
        check("2 a:0 b:1 c:2 a:3", "4/c,a");
        check("1", "0/");
        System.out.println("24-RecentKeys  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
