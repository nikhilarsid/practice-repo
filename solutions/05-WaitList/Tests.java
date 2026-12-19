package s05;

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
        check("JOIN:a:2 SEAT:x:2", "a");
        check("JOIN:a:5 SEAT:x:5", "a");
        check("JOIN:z:4 JOIN:a:1 SEAT:x:2", "");
        check("JOIN:a:3 JOIN:a:1 SEAT:x:1", "");
        check("JOIN:z:2 JOIN:b:1 SEAT:x:3", "z,b");
        check("JOIN:x:4 EXIT:x:0 JOIN:b:5 SEAT:x:2 SEAT:x:5", "b");
        System.out.println("05-WaitList  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
