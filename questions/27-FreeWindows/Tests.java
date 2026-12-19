package q27;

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
        check("1-9", "1-9");
        check("1-9 3-5", "1-3,5-9");
        check("1-9 2-8 3-4", "1-2,8-9");
        check("1-9 12-15", "1-9");
        check("2-5 0-8", "");
        check("0-8 6-7 1-5 2-3", "0-1,5-6,7-8");
        System.out.println("27-FreeWindows  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
