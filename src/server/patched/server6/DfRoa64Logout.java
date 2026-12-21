
public final class DfRoa64Logout {
    private DfRoa64Logout() { }
    public static boolean immediate() { return "roa64".equals(System.getProperty("dfhost.clientProfile")); }
}
