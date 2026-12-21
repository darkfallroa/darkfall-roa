// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class day
extends dao {
    public day(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, boolean bl, String string2, nlg nlg2) {
        super(sFPlayerAccessLevelType, n, string, bl, string2, String.class, nlg2);
    }

    @Override
    protected Object app(String string) {
        return string;
    }

    @Override
    public final nlg aar(Object object) {
        assert (object instanceof String);
        return new nly((String)object);
    }

    @Override
    protected asq hzv() {
        return new asu();
    }

    @Override
    protected Object aas(Object object) {
        return object;
    }
}

