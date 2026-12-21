// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class jlo {
    private static final int jJX = 256;
    public static final int jJY = 257;
    private static Map jJZ = kvs.cgz();
    private static jlo jKa = new jlo();

    public static jlo bSi() {
        return jKa;
    }

    public static String Fw(int n2) {
        anx anx2 = (anx)jJZ.get(n2);
        if (anx2 == null) {
            return null;
        }
        return anx2.Name;
    }

    public static int pz(String string) {
        if (string == null) {
            return -1;
        }
        anx anx2 = (anx)jJZ.get(string);
        if (anx2 != null) {
            return anx2.Type;
        }
        return -1;
    }

    private static void a(anx anx2) {
        Integer n2 = new Integer(anx2.Type);
        assert (!jJZ.containsKey(n2));
        assert (!jJZ.containsKey(anx2.Name));
        jJZ.put(n2, anx2);
        jJZ.put(anx2.Name, anx2);
    }

    private jlo() {
    }

    public void initialize() {
        this.bSj();
    }

    private void bSj() {
        jlo.a(new anx(this, 257, "pf_Test Of System"));
    }
}

