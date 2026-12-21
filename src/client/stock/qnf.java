// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.framework.components.SFComponentClanRoster;

public class qnf
implements Comparator {
    final /* synthetic */ SFComponentClanRoster cgft;

    public qnf(SFComponentClanRoster sFComponentClanRoster) {
        this.cgft = sFComponentClanRoster;
    }

    public int aaa(jjm jjm2, jjm jjm3) {
        int n = this.aab(jjm2, jjm3);
        return this.cgft.clhp ? -n : n;
    }

    private int aab(jjm jjm2, jjm jjm3) {
        switch (this.cgft.cgep.ordinal()) {
            case 1: {
                int n = jjm2.nyi() - jjm3.nyi();
                return n != 0 ? n : this.aac(jjm2, jjm3);
            }
            case 2: {
                int n = this.aad(jjm2) - this.aad(jjm3);
                return n != 0 ? n : this.aac(jjm2, jjm3);
            }
            case 3: {
                if (jjm2.bla() != jjm3.bla()) {
                    return jjm2.bla() ? 1 : -1;
                }
                return this.aac(jjm2, jjm3);
            }
            case 4: {
                long l;
                long l2 = jjm2.bla() ? Long.MAX_VALUE : jjm2.nyj();
                long l3 = l = jjm3.bla() ? Long.MAX_VALUE : jjm3.nyj();
                if (l2 != l) {
                    return l2 < l ? -1 : 1;
                }
                return this.aac(jjm2, jjm3);
            }
        }
        return this.aac(jjm2, jjm3);
    }

    private int aac(jjm jjm2, jjm jjm3) {
        String string = jjm2.euy() == null ? "" : jjm2.euy();
        String string2 = jjm3.euy() == null ? "" : jjm3.euy();
        return string.compareToIgnoreCase(string2);
    }

    private int aad(jjm jjm2) {
        return jjm2.ayk() == null ? 0 : jjm2.ayk().size();
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((jjm)object, (jjm)object2);
    }
}

