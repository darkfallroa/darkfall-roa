// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class das
extends dav {
    public das(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, boolean bl, nfi nfi2, double d, double d2, nlg nlg2) {
        super(sFPlayerAccessLevelType, n, string, bl, nfi.class, nfi2, new nfi(d), new nfi(d2), nlg2);
    }

    @Override
    protected Object app(String string) {
        double d = Double.parseDouble(string);
        return new nfi(d);
    }

    @Override
    public final nlg aar(Object object) {
        assert (object instanceof nfi);
        return new nly(Double.toString(((nfi)object).sas()));
    }

    @Override
    protected asq hzv() {
        return new asj();
    }

    @Override
    protected Object aas(Object object) {
        assert (object instanceof nfi);
        return new nfi((nfi)object);
    }
}

