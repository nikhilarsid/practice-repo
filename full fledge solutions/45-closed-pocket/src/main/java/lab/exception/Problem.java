package lab.exception;

public class Problem extends RuntimeException {
    public final int status;
    public Problem(int status, String detail) {
        super(detail);
        this.status = status;
    }
    public static void require(boolean ok, int code, String detail) {
        if (!ok) throw new Problem(code, detail);
    }
}
