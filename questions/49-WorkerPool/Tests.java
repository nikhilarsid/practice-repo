package q49;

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
        check("1 a:0:2", "0:2");
        check("2 a:0:3 b:0:2 c:1:4", "0:3,1:2,1:6");
        check("1 a:5:2", "0:7");
        check("2 a:3:1 b:4:2", "0:4,1:6");
        check("1 a:0:5 b:2:2", "0:5,0:7");
        check("3", "");
        System.out.println("49-WorkerPool  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
