// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class hyv
extends ezp {
    public hyv(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, boolean bl2, hnz hnz2, hbe hbe2) {
        super(sFPlayerAccessLevelType, n2, string, bl2, hnz2, hnz.class, hbe2);
    }

    @Override
    protected Object ep(String string) {
        return hnz.mc(string);
    }

    @Override
    public final hbe A(Object object) {
        assert (object instanceof hnz);
        return ((hnz)object).booleanValue() ? eab.eRl : eab.eRm;
    }

    @Override
    protected enm VJ() {
        return new hkz();
    }

    @Override
    protected Object B(Object object) {
        assert (object instanceof hnz);
        return new hnz(((hnz)object).booleanValue());
    }
}

