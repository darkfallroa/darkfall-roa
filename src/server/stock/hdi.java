// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class hdi
extends ezp {
    public hdi(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, boolean bl2, String string2, hbe hbe2) {
        super(sFPlayerAccessLevelType, n2, string, bl2, string2, String.class, hbe2);
    }

    @Override
    protected Object ep(String string) {
        return string;
    }

    @Override
    public final hbe A(Object object) {
        assert (object instanceof String);
        return new lns((String)object);
    }

    @Override
    protected enm VJ() {
        return new cho();
    }

    @Override
    protected Object B(Object object) {
        return object;
    }
}

