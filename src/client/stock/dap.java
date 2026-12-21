// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class dap
extends dao {
    public dap(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, boolean bl, nek nek2, nlg nlg2) {
        super(sFPlayerAccessLevelType, n, string, bl, nek2, nek.class, nlg2);
    }

    @Override
    protected Object app(String string) {
        return nek.bqk(string);
    }

    @Override
    public final nlg aar(Object object) {
        assert (object instanceof nek);
        return ((nek)object).rzh() ? nfb.bqld : nfb.bqle;
    }

    @Override
    protected asq hzv() {
        return new asf();
    }

    @Override
    protected Object aas(Object object) {
        assert (object instanceof nek);
        return new nek(((nek)object).rzh());
    }
}

