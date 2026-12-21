// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.util.SFGUID;

public class ixv {
    private final Map asql = new HashMap();

    public ixv(afm[] afmArray) {
        if (afmArray != null) {
            for (int i = 0; i < afmArray.length; ++i) {
                afm afm2 = afmArray[i];
                if (afm2 == null) continue;
                this.asql.put(afm2.getType(), afm2);
            }
        }
    }

    public final SFGUID czz(int n) {
        afm afm2 = (afm)this.asql.get(n);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof afw)) {
            return null;
        }
        return ((afw)afm2).aoo();
    }

    public final String daa(int n) {
        Integer n2 = new Integer(n);
        afm afm2 = (afm)this.asql.get(n2);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof agi)) {
            return null;
        }
        return ((agi)afm2).aqc();
    }

    public final nlg dab(int n) {
        String string = this.daa(n);
        if (string == null) {
            return null;
        }
        return new nly(string);
    }

    public final Float dac(int n) {
        Integer n2 = new Integer(n);
        afm afm2 = (afm)this.asql.get(n2);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof afu)) {
            return null;
        }
        return new Float(((afu)afm2).aom());
    }

    public final Integer dad(int n) {
        Integer n2 = new Integer(n);
        afm afm2 = (afm)this.asql.get(n2);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof afx)) {
            return null;
        }
        return new Integer(((afx)afm2).aop());
    }

    public final Boolean dae(int n) {
        Integer n2 = new Integer(n);
        afm afm2 = (afm)this.asql.get(n2);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof afs)) {
            return null;
        }
        return ((afs)afm2).aoa();
    }

    public final aft daf(int n) {
        afm afm2 = (afm)this.asql.get(n);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof aft)) {
            return null;
        }
        return (aft)afm2;
    }

    public int npe() {
        Integer n = this.dad(9760);
        if (n == null) {
            return 0;
        }
        int n2 = n;
        switch (n2) {
            case 1: 
            case 2: 
            case 3: {
                return n2;
            }
        }
        return 0;
    }

    public SFDarkfallConstants$PvpFlag npf() {
        Integer n = this.dad(11104);
        if (n == null) {
            return SFDarkfallConstants$PvpFlag.red;
        }
        return SFDarkfallConstants$PvpFlag.getFlag(n);
    }

    public boolean npg() {
        Boolean bl = this.dae(1312);
        if (bl == null) {
            return false;
        }
        return bl;
    }

    public int nph() {
        Integer n = this.dad(1296);
        if (n == null) {
            return 0;
        }
        return n;
    }
}

