// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import spenefett.input.framework.action.SFModifierOfAction;

public class lmn {
    private static final nlg bdkc = new nly("+");
    protected static final llk bdkd = llk.bdbh;
    public final lnd bdke;
    public final Set bdkf;
    public final lmz bdkg;

    public static boolean aaa(lmn lmn2, lmn lmn3) {
        return nle.aaj(lmn2, lmn3);
    }

    public static lmn aaa(String string, lnd lnd2) {
        Object object;
        EnumSet enumSet;
        int n = string.lastIndexOf(43);
        if (n == -1) {
            enumSet = EnumSet.noneOf(SFModifierOfAction.class);
        } else {
            object = string.substring(0, n);
            string = string.substring(n + 1);
            enumSet = lmn.aab((String)object, lnd2);
        }
        object = lnd2.bep(string);
        if (object == null) {
            throw new IllegalArgumentException(string);
        }
        return new lmn(lnd2, (lmz)object, enumSet);
    }

    public lmn(lnd lnd2, lmz lmz2, Set set2) {
        assert (lnd2 != null);
        assert (lmz2 != null);
        assert (set2 != null);
        this.bdke = lnd2;
        this.bdkg = lmz2;
        this.bdkf = Collections.unmodifiableSet(set2);
    }

    public final nlg qgx() {
        return new nly(this.qgy());
    }

    public final boolean aab(lmn lmn2) {
        return this.bdkg == lmn2.bdkg && this.bdkf.equals(lmn2.bdkf);
    }

    public final String qgy() {
        String string;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = this.bdkg.getName();
        if (this.bdke.bep(string2) != this.bdkg) {
            stringBuilder.append(this.bdkg.qhh().getName());
            stringBuilder.append(":");
        }
        if ((string = lmn.aaa(this.bdkf, this.bdke)).length() > 0 && !string.equals(string2)) {
            stringBuilder.append(string);
            stringBuilder.append("+");
        }
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int n = this.bdkg.qhi() << 16;
        return n |= this.bdkf.hashCode();
    }

    public boolean equals(Object object) {
        if (object instanceof lmn) {
            return this.aab((lmn)object);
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

    private static String aaa(Set set2, lnd lnd2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (SFModifierOfAction sFModifierOfAction : set2) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append("+");
            }
            lmz lmz2 = lnd2.aaa(sFModifierOfAction);
            stringBuilder.append(lmz2.getName());
        }
        return stringBuilder.toString();
    }

    private static boolean aaa(lmz lmz2) {
        for (SFModifierOfAction sFModifierOfAction : SFModifierOfAction.ListOfValue) {
            if (!sFModifierOfAction.name().equals(lmz2.getName())) continue;
            return true;
        }
        return false;
    }

    private static EnumSet aab(String string, lnd lnd2) {
        EnumSet<SFModifierOfAction> enumSet = EnumSet.noneOf(SFModifierOfAction.class);
        int n = string.length();
        int n2 = 0;
        while (n2 < n) {
            String string2;
            lmz lmz2;
            int n3 = string.indexOf(43, n2);
            if (n3 == -1) {
                n3 = n;
            }
            if ((lmz2 = lnd2.bep(string2 = string.substring(n2, n3))) == null) {
                throw new IllegalArgumentException();
            }
            SFModifierOfAction sFModifierOfAction = lnd2.aab(lmz2);
            if (sFModifierOfAction == null) {
                throw new IllegalArgumentException();
            }
            if (enumSet.contains((Object)sFModifierOfAction)) {
                // empty if block
            }
            enumSet.add(sFModifierOfAction);
            n2 = n3 + 1;
        }
        return enumSet;
    }
}

