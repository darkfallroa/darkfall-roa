// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;

public class jiq {
    public static final Map jBq = kvs.cgz();
    private static Set jBr = null;

    public static void a(apd apd2) {
        jBq.put(new Integer(apd2.getId()), apd2);
    }

    public static apd Fj(int n2) {
        return (apd)jBq.get(new Integer(n2));
    }

    public static Set bQv() {
        return jBr;
    }

    public static void u(Set set) {
        jBr = set;
    }
}

