// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class hgb
extends hup {
    public hgb(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, boolean bl2, hkv hkv2, double d2, double d3, hbe hbe2) {
        super(sFPlayerAccessLevelType, n2, string, bl2, hkv.class, hkv2, new hkv(d2), new hkv(d3), hbe2);
    }

    @Override
    protected Object ep(String string) {
        double d2 = Double.parseDouble(string);
        return new hkv(d2);
    }

    @Override
    public final hbe A(Object object) {
        assert (object instanceof hkv);
        return new lns(Double.toString(((hkv)object).doubleValue()));
    }

    @Override
    protected enm VJ() {
        return new fm();
    }

    @Override
    protected Object B(Object object) {
        assert (object instanceof hkv);
        return new hkv((hkv)object);
    }
}

