// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFOutSocket;
import spenefett.util.SFOutSocket$OutSocketTypes;

public class nhv {
    public static final int btiu = 0;
    public static final int btiv = 1;
    public static final int btiw = 2;
    public static final int btix = 3;
    public static final int btiy = 4;
    public static final int btiz = 5;
    public static final int btja = 6;
    public static final String[] btjb = new String[]{"Debug", "Verbose", "Info", "Notice", "Warning", "Error", "Fatal"};
    private mea biyh = null;
    public static int btjc = 0;
    private static final nhv btjd = new nhv();
    private StringBuilder bnqx = new StringBuilder();
    private nsf agw = null;
    private SFOutSocket btje = null;
    private static final String btjf = "\r\n";

    private nhv() {
    }

    public final void aaa(nsf nsf2) {
        this.agw = nsf2;
    }

    public final void sgv() {
        if (this.btje == null) {
            this.btje = new SFOutSocket(20000, 10000);
            this.btje.sgp();
            this.btje.log(0, "Modules::Application", "Instance ID");
        }
    }

    public final void aaa(SFOutSocket$OutSocketTypes sFOutSocket$OutSocketTypes) {
        if (this.btje == null) {
            this.btje = new SFOutSocket(sFOutSocket$OutSocketTypes);
            this.btje.sgp();
            this.btje.log(0, "Modules::Application", "Instance ID");
        }
    }

    public final void sgw() {
        if (this.btje != null) {
            this.btje.close();
            this.btje = null;
        }
    }

    public static final nhv sgx() {
        return btjd;
    }

    public static final int sgy() {
        return btjc;
    }

    public static final void dxo(int n) {
        System.out.println("\n\n\n SFOut: Warning Level set to [" + btjb[n] + "]\n\n");
        btjc = n;
    }

    public static final void aav(int n, String string, String string2) {
        if (btjc <= n) {
            btjd.aaw(n, string, string2);
        }
    }

    public static final void aaa(boolean bl, int n, String string, String string2) {
        if (bl) {
            nhv.aav(n, string, string2);
        }
    }

    public static final void brk(String string) {
        nhv.aav(0, "", string);
    }

    public static final void acv(String string, String string2) {
    }

    public static final void acw(String string, String string2) {
    }

    public static final void acx(String string, String string2) {
    }

    public static final void acy(String string, String string2) {
    }

    public static final void acz(String string, String string2) {
        nhv.aav(5, string, string2);
    }

    public static void brl(String string) {
    }

    private final void aaw(int n, String string, String object) {
        if (!SFDarkfallConfig.bplo) {
            return;
        }
        if (((String)object).length() > 2048) {
            System.out.println((String)object);
        }
        if (this.btje != null) {
            this.btje.log(n, string, (String)object);
            return;
        }
        if (this.agw != null) {
            if (btjc <= n) {
                this.agw.aax(n, string, (String)object);
            }
            if (this.biyh != null && n > 3) {
                gxh gxh2 = new gxh();
                gxh2.bfa(net.bovv);
                gxh2.aal(net.bovv);
                String string2 = nfe.dwr(2);
                gxh2.awm(string2);
                switch (n) {
                    case 5: {
                        object = "# ERROR : " + string + ": " + (String)object;
                        break;
                    }
                    case 4: {
                        object = "#WARNING: " + string + ": " + (String)object;
                        break;
                    }
                    case 3: {
                        object = "#NOTICE : " + string + ": " + (String)object;
                        break;
                    }
                    case 2: {
                        object = "#INFO   : " + string + ": " + (String)object;
                        break;
                    }
                    case 1: {
                        object = "#VERBOSE: " + string + ": " + (String)object;
                        break;
                    }
                    default: {
                        object = "#DEBUG  : " + string + ": " + (String)object;
                    }
                }
                gxh2.awn((String)object);
                this.biyh.aaa(gxh2);
            }
            return;
        }
        if (btjc <= n) {
            switch (n) {
                case 5: {
                    this.bnqx.append("# ERROR : ");
                    break;
                }
                case 4: {
                    this.bnqx.append("#WARNING: ");
                    break;
                }
                case 3: {
                    this.bnqx.append("#NOTICE : ");
                    break;
                }
                case 2: {
                    this.bnqx.append("#INFO   : ");
                    break;
                }
                case 1: {
                    this.bnqx.append("#VERBOSE: ");
                    break;
                }
                default: {
                    this.bnqx.append("#DEBUG  : ");
                }
            }
            this.bnqx.append(string).append(": ").append((String)object);
            if (n == 5) {
                System.err.println(this.bnqx.toString());
                System.err.flush();
            } else {
                System.out.println(this.bnqx.toString());
            }
            this.bnqx.setLength(0);
        }
    }

    public static final void aad(String string, Throwable throwable) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        throwable.printStackTrace(printWriter);
        String string2 = stringWriter.toString();
        int n = 0;
        while (n < string2.length()) {
            int n2 = string2.indexOf(btjf, n);
            if (n2 == -1) {
                n2 = string2.length();
            }
            String string3 = string2.substring(n, n2);
            nhv.aav(5, string, string3);
            n = n2 + btjf.length();
        }
    }

    public static final String aae(String string, Throwable throwable) {
        Appendable appendable = new StringWriter();
        PrintWriter printWriter = new PrintWriter((Writer)appendable);
        throwable.printStackTrace(printWriter);
        String string2 = ((StringWriter)appendable).toString();
        appendable = new StringBuilder();
        int n = 0;
        while (n < string2.length()) {
            int n2 = string2.indexOf(10, n);
            if (n2 == -1) {
                n2 = string2.length();
            }
            ((StringBuilder)appendable).append(string2.substring(n, n2));
            ((StringBuilder)appendable).append("\n");
            n = n2 + 1;
        }
        return ((StringBuilder)appendable).toString();
    }

    public static final String aab(Throwable throwable) {
        StackTraceElement[] stackTraceElementArray = throwable.getStackTrace();
        return stackTraceElementArray[0].getClassName() + ": " + stackTraceElementArray[0].getMethodName() + "() " + String.valueOf(throwable.getCause());
    }

    public static final void dxp(int n) {
        List list = nfe.dws(2);
        String string = "don't do this.";
        for (String string2 : list) {
            nhv.aav(n, string, string2);
        }
    }
}

