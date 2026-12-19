package s36;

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
        check("+a -a", "1");
        check("+a +b -b -a", "2");
        check("+a +b -a -b", "INVALID");
        check("+a", "INVALID");
        check("-z", "INVALID");
        check("+a -a +b +c -c -b", "2");
        System.out.println("36-NestedLabels  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
