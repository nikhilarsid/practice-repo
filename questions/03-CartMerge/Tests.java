package q03;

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
        check("ADD:a:2", "1/2");
        check("ADD:a:7 ADD:a:5", "1/9");
        check("ADD:a:3 SET:a:2", "1/2");
        check("SET:x:0", "0/0");
        check("ADD:x:3 ADD:y:2 DEL:x:0", "1/2");
        check("SET:x:9 ADD:y:8 ADD:x:2", "2/17");
        System.out.println("03-CartMerge  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
