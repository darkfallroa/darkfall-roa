// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import spenefett.input.framework.action.SFModifierOfAction;

public class lmh {
    private static final hbe lnz = new lns("+");
    protected static final hlf gJ = hlf.ioy;
    public final jav baK;
    public final Set oG;
    public final lgq lnA;

    public static boolean a(lmh lmh2, lmh lmh3) {
        return eoq.f(lmh2, lmh3);
    }

    public static lmh a(String string, jav jav2) {
        Object object;
        EnumSet enumSet;
        int n2 = string.lastIndexOf(43);
        if (n2 == -1) {
            enumSet = EnumSet.noneOf(SFModifierOfAction.class);
        } else {
            object = string.substring(0, n2);
            string = string.substring(n2 + 1);
            enumSet = lmh.b((String)object, jav2);
        }
        object = jav2.jD(string);
        if (object == null) {
            throw new IllegalArgumentException(string);
        }
        return new lmh(jav2, (lgq)object, enumSet);
    }

    public lmh(jav jav2, lgq lgq2, Set set) {
        assert (jav2 != null);
        assert (lgq2 != null);
        assert (set != null);
        this.baK = jav2;
        this.lnA = lgq2;
        this.oG = Collections.unmodifiableSet(set);
    }

    public final hbe KQ() {
        return new lns(this.aqY());
    }

    public final boolean a(lmh lmh2) {
        return this.lnA == lmh2.lnA && ((Object)this.oG).equals(lmh2.oG);
    }

    public final String aqY() {
        String string;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = this.lnA.getName();
        if (this.baK.jD(string2) != this.lnA) {
            stringBuilder.append(this.lnA.asr().getName());
            stringBuilder.append(":");
        }
        if ((string = lmh.a(this.oG, this.baK)).length() > 0 && !string.equals(string2)) {
            stringBuilder.append(string);
            stringBuilder.append("+");
        }
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int n2 = this.lnA.ass() << 16;
        return n2 |= ((Object)this.oG).hashCode();
    }

    public boolean equals(Object object) {
        if (object instanceof lmh) {
            return this.a((lmh)object);
        }
        if (object == null) {
            return false;
        }
        assert (false);
        return false;
    }

    public String toString() {
        return null;
    }

    private static String a(Set set, jav jav2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (SFModifierOfAction sFModifierOfAction : set) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append("+");
            }
            lgq lgq2 = jav2.a(sFModifierOfAction);
            stringBuilder.append(lgq2.getName());
        }
        return stringBuilder.toString();
    }

    private static boolean b(lgq lgq2) {
        for (SFModifierOfAction sFModifierOfAction : SFModifierOfAction.ListOfValue) {
            if (!sFModifierOfAction.name().equals(lgq2.getName())) continue;
            return true;
        }
        return false;
    }

    private static EnumSet b(String string, jav jav2) {
        EnumSet<SFModifierOfAction> enumSet = EnumSet.noneOf(SFModifierOfAction.class);
        int n2 = string.length();
        int n3 = 0;
        while (n3 < n2) {
            String string2;
            lgq lgq2;
            int n4 = string.indexOf(43, n3);
            if (n4 == -1) {
                n4 = n2;
            }
            if ((lgq2 = jav2.jD(string2 = string.substring(n3, n4))) == null) {
                throw new IllegalArgumentException();
            }
            SFModifierOfAction sFModifierOfAction = jav2.a(lgq2);
            if (sFModifierOfAction == null) {
                throw new IllegalArgumentException();
            }
            if (enumSet.contains((Object)sFModifierOfAction)) {
                // empty if block
            }
            enumSet.add(sFModifierOfAction);
            n3 = n4 + 1;
        }
        return enumSet;
    }
}

