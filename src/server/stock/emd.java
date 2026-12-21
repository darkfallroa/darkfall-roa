// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class emd
extends hup {
    public emd(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, boolean bl2, lth lth2, int n3, int n4, hbe hbe2) {
        super(sFPlayerAccessLevelType, n2, string, bl2, lth.class, lth2, new lth(n3), new lth(n4), hbe2);
    }

    @Override
    protected Object ep(String string) {
        try {
            int n2 = Integer.parseInt(string);
            return new lth(n2);
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    public final hbe A(Object object) {
        assert (object instanceof lth);
        return new lns(Integer.toString(((lth)object).intValue()));
    }

    @Override
    protected enm VJ() {
        return new kyx();
    }

    @Override
    protected Object B(Object object) {
        assert (object instanceof lth);
        return new lth(((lth)object).intValue());
    }
}

