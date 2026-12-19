package q26;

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
        check("1-3", "1");
        check("1-2 2-4", "1");
        check("0-9 1-4 2-5", "3");
        check("1-3 1-3 4-5 0-6", "3");
        check("1-4 1-4", "2");
        check("0-2 1-3 2-4", "2");
        System.out.println("26-MeetingRooms  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
