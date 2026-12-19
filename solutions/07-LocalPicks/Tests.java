package s07;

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
        check("IN 1 a:IN:2", "a");
        check("IN 2 b:IN:4 a:IN:4", "a,b");
        check("IN 1 a:IND:9 b:IN:2", "b");
        check("X 0 a:X:1", "");
        check("X 2 a:X:1 b:X:8 c:X:4", "b,c");
        check("Z 3 a:Y:0", "");
        System.out.println("07-LocalPicks  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
