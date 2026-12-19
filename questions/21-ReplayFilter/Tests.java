package q21;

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
        check("5 a:0", "a:0");
        check("5 a:0 a:4 a:5", "a:0,a:5");
        check("5 a:0 a:4 a:6", "a:0,a:6");
        check("1 a:0 b:0 a:0", "a:0,b:0");
        check("2 x:0 x:2 x:4", "x:0,x:2,x:4");
        check("3", "");
        System.out.println("21-ReplayFilter  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
